package com.learn.ecommerce;

import com.learn.ecommerce.jdbc.DatabaseInitializer;

public class Application {
    public static void main(String[] args) {
        System.out.println("Application Running...");
        DatabaseInitializer.initialize();
    }

    public static int add(int a, int b) {
        int x = a;
        int y = b;
        int sum = x + y;
        return sum;
    }
}
