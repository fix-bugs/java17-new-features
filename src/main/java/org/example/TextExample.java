package org.example;

public class TextExample {

    public static void main(String[] args) {
        String strOld = "A"
                + "B"
                + "C"
                + "'D'"
                + "`E`";

        String strNew = """
                A
                B
                C
                'D'
                `E`
                """;
    }
}
