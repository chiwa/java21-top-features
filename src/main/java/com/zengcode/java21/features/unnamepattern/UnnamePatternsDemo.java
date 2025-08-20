package com.zengcode.java21.features.unnamepattern;

import com.zengcode.java21.features.record.pattern.RecordPatternsDemo.Product;

public class UnnamePatternsDemo {
    public static boolean isExpensiveProduct(Object o) {
        if (o instanceof Product(_, double price)) {
            return price > 1000;
        }
        return false;
    }
}
