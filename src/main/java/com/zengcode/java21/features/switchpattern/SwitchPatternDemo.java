package com.zengcode.java21.features.switchpattern;

import com.zengcode.java21.features.record.pattern.RecordPatternsDemo;

public class SwitchPatternDemo {
    public static String describe(Object o) {
        return switch (o) {
            case null -> "null";
            case Integer i when i > 0 -> "positive int";
            case Integer i when i < 0 -> "negative int";
            case Integer i -> "int";
            case String s -> "string(" + s.length() + ")";
            case RecordPatternsDemo.Product(var name, var price) -> "product:" + name + "@" + price;
            default -> "unknown";
        };
    }
}
