package net.minecraft.src;

import java.util.*;

public class ItemTags {
    private static final Map<String, Set<Item>> byTag = new HashMap<String, Set<Item>>();

    static void register(String tag, Item item) {
        Set<Item> set = byTag.get(tag);
        if (set == null) byTag.put(tag, set = new HashSet<Item>());
        set.add(item);
    }

    public static Set<Item> getItems(String tag) {
        Set<Item> set = byTag.get(tag);
        return set != null ? set : Collections.<Item>emptySet();
    }
}