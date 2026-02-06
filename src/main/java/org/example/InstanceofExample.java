package org.example;

public class InstanceofExample {

    public static void main(String[] args) {
        Object obj = "string";

        if (obj instanceof String) {
            String str = (String) obj;
        } else if (obj instanceof Integer num) { // 新写法，instanceof 后面直接定义类型
            int numInt = num.intValue();
        }
    }
}
