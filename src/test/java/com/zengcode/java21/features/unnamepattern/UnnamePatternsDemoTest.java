package com.zengcode.java21.features.unnamepattern;

import com.zengcode.java21.features.record.pattern.RecordPatternsDemo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnnamePatternsDemoTest {
    @Test
    void isExpensiveProduct_should_ignore_unused_fields() {
        assertTrue(UnnamePatternsDemo.isExpensiveProduct(new RecordPatternsDemo.Product("MacBook", 45000)));
        assertFalse(UnnamePatternsDemo.isExpensiveProduct(new RecordPatternsDemo.Product("Pen", 15)));
    }

}