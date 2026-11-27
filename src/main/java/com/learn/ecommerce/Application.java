package main.java.com.learn.ecommerce;

public class Application {
    public static void main(String[] args) {
        System.out.println("Application Running...");
        // Sum
        int result = add(5, 3);
        System.out.println("Sum: " + result);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
