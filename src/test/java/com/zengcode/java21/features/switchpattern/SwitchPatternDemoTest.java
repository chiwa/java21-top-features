package com.zengcode.java21.features.switchpattern;

import com.zengcode.java21.features.record.pattern.RecordPatternsDemo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SwitchPatternDemoTest {
    @Test
    void describe_should_match_by_pattern() {
        assertEquals("positive int", SwitchPatternDemo.describe(10));
        assertEquals("negative int", SwitchPatternDemo.describe(-10));
        assertEquals("string(5)", SwitchPatternDemo.describe("hello"));
        assertEquals("product:Pen@15.0", SwitchPatternDemo.describe(new RecordPatternsDemo.Product("Pen", 15.0)));
    }
}