package net.minecraft.src;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Localization {
    private static final Map<String, String> strings = new HashMap<String, String>();
    private static final Map<String, String> fallback = new HashMap<String, String>();

    public static void load(String lang) {
        fallback.clear();
        read("/lang/en_US.lang", fallback); // always load English as fallback
        strings.clear();
        if (!lang.equals("en_US")) read("/lang/" + lang + ".lang", strings);

        System.out.println("Localization: loaded " + fallback.size() + " strings");
    }

    private static void read(String path, Map<String, String> out) {
        InputStream in = Localization.class.getResourceAsStream(path);
        if (in == null) {
            System.out.println("Localization: could not find " + path);
            return;
        }

        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int eq = line.indexOf('=');
                if (eq > 0) out.put(line.substring(0, eq).trim(), line.substring(eq + 1).trim());
            }
            r.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        String s = strings.get(key);
        if (s == null) {
            // System.out.println("Localization: could not get key " + key);
            s = fallback.get(key);
        }
        return s != null ? s : key; // show the key if missing, so gaps are obvious
    }

    public static boolean has(String key) {
        return strings.containsKey(key) || fallback.containsKey(key);
    }
}