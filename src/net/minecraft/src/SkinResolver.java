package net.minecraft.src;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SkinResolver {
    private static final Pattern ID = Pattern.compile("\"id\"\\s*:\\s*\"([0-9a-fA-F]+)\"");
    private static final Pattern VALUE = Pattern.compile("\"value\"\\s*:\\s*\"([^\"]+)\"");
    private static final Pattern SKIN = Pattern.compile("\"SKIN\"\\s*:\\s*\\{\\s*\"url\"\\s*:\\s*\"([^\"]+)\"");

    // "" means "looked up, no custom skin", so we don't ask again
    private static final ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<String, String>();

    private static String get(String address) throws Exception {
        HttpURLConnection c = (HttpURLConnection)new URL(address).openConnection();
        c.setConnectTimeout(5000);
        c.setReadTimeout(5000);
        if(c.getResponseCode() != 200) {
            return null;   // 204/404 = no such user or no profile
        }

        InputStream in = c.getInputStream();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int n;
        while((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        in.close();
        return new String(out.toByteArray(), "UTF-8");
    }

    /** Blocking. Call from a background thread. Returns null if there's no custom skin. */
    public static String resolveSkinUrl(String username) {
        String cached = cache.get(username);
        if(cached != null) {
            return cached.isEmpty() ? null : cached;
        }

        String result = "";
        try {
            String lookup = get("https://api.mojang.com/users/profiles/minecraft/" + URLEncoder.encode(username, "UTF-8"));
            Matcher m = lookup == null ? null : ID.matcher(lookup);
            if(m != null && m.find()) {
                String profile = get("https://sessionserver.mojang.com/session/minecraft/profile/" + m.group(1));
                m = profile == null ? null : VALUE.matcher(profile);
                if(m != null && m.find()) {
                    String json = new String(Base64.getDecoder().decode(m.group(1)), "UTF-8");
                    m = SKIN.matcher(json);
                    if(m.find()) {
                        result = m.group(1).replace("\\/", "/");
                    }
                }
            }
        } catch(Exception e) {
            e.printStackTrace();
            return null;   // network error: don't cache, allow a retry later
        }

        cache.put(username, result);
        return result.isEmpty() ? null : result;
    }
}