package com.zengcode.java21.features.string.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringTemplatesDemoTest {

    @Test
    void orderLine_should_interpolate_values() {
        String out = StringTemplatesDemo.orderLine("Laptop", 2, 19990.0);
        assertTrue(out.contains("Product=Laptop"));
        assertTrue(out.contains("qty=2"));
        assertTrue(out.contains("amount=39980.0"));
    }
}