package test.java.com.learn.ecommerce;
import main.java.com.learn.ecommerce.Application;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestApplication {
    @Test
    void testAdd() {
        int result = Application.add(5, 3);
        assertEquals(8, result);
    }
}