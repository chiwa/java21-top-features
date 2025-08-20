package com.zengcode.java21.features.record.pattern;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecordPatternsDemoTest {
    @Test
    void total_should_destructure_record() {
        var order = new RecordPatternsDemo.Order(new RecordPatternsDemo.Product("Book", 250.0), 3);
        assertEquals(750.0, RecordPatternsDemo.total(order));
    }

    @Test
    void validate_should_detect_invalid_values() {
        var badOrder = new RecordPatternsDemo.Order(new RecordPatternsDemo.Product("Pen", 0.0), 2);
        assertEquals("invalid price", RecordPatternsDemo.validate(badOrder));
    }

    @Test
    void validate_should_ok() {
        var badOrder = new RecordPatternsDemo.Order(new RecordPatternsDemo.Product("Pen", 20.00), 2);
        assertEquals("ok", RecordPatternsDemo.validate(badOrder));
    }
}