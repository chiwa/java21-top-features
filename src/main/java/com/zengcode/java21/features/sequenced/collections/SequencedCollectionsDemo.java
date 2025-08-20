package com.zengcode.java21.features.sequenced.collections;

import java.util.ArrayList;
import java.util.List;
public class SequencedCollectionsDemo {
    public static List<String> headTailDemo() {
        List<String> names = new ArrayList<>(List.of("A", "B", "C"));
        names.addFirst("HEAD");
        names.addLast("TAIL");
        return names;
    }

    public static List<String> headTailDemo2() {
        List<String> names = new ArrayList<>(List.of("A", "B", "C"));
        names.addFirst("HEAD");
        names.addLast("TAIL");
        var rev = names.reversed();
        rev.add("NEW_ONE");
        return names;
    }

    public static String firstLast(List<String> list) {
        return list.getFirst() + ":" + list.getLast();
    }

    public static String reverseFirstLast(List<String> list) {
        list = list.reversed();
        return list.getFirst() + ":" + list.getLast();
    }
}