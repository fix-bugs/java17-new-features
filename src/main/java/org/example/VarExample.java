package org.example;

public class VarExample {

    public static void main(String[] args) {
        String strA = "hello world";
        System.out.printf("strA(String): %s\n", strA);
        var strB = "i am var string";
        System.out.printf("strB(var): %s\n", strB);
        strB = "var string changed";
        System.out.printf("arter strB(var) change: %s", strB);
    }
}
