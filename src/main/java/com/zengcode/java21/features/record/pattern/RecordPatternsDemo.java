package com.zengcode.java21.features.record.pattern;

public class RecordPatternsDemo {
    public record Product(String name, double price){}
    public record Order(Product product, int qty){}

    public static double total(Object o) {
        if (o instanceof Order(Product(var n, double p), int qty)) {
            return p * qty;
        }
        return 0.0;
    }

    public static String validate(Object obj) {
        return switch (obj) {
            case Order(Product(var n, double p), int qty) when p <= 0 -> "invalid price";
            case Order(Product(var n, double p), int qty) when qty <= 0 -> "invalid qty";
            case Order(Product(var n, double p), int qty) -> "ok";
            default -> "not an order";
        };
    }
}
