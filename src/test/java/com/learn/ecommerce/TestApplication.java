package com.learn.ecommerce;
import com.learn.ecommerce.Application;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestApplication {
    @Test
    void testAdd() {
        int result = Application.add(5, 3);
        assertEquals(8, result);
    }
}