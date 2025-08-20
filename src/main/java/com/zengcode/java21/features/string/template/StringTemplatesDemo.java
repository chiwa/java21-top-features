package com.zengcode.java21.features.string.template;

public class StringTemplatesDemo {

    public static String orderLine(String product, int qty, double price) {
        double amount = qty * price;
        return STR."Product=\{product}, qty=\{qty}, amount=\{amount}";
    }
}
