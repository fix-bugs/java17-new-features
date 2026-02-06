package org.example;

public class SwitchExample {

    public static void main(String[] args) {
        Day day = Day.FRIDAY;
        int result = 0;
        switch (day) {
            case MONDAY:
            case FRIDAY:
            case SUNDAY:
                result = 6;
                break;
            case TUESDAY:
                result = 7;
                break;
            case THURSDAY:
            case SATURDAY:
                result = 8;
                break;
            case WEDNESDAY:
                result = 9;
                break;
            default:
                throw new IllegalStateException("invalid params day: " + day);
        }

        System.out.println(result);

        // 新写法
        result = switch (day) {
            case MONDAY, FRIDAY, SUNDAY -> 6;
            case TUESDAY -> 7;
            case THURSDAY, SATURDAY -> 8;
            case WEDNESDAY -> 9;
            default -> throw new IllegalStateException("invalid params day: " + day);
        };
        System.out.println(result);

        // yield 用法, 用于返回值
        result = switch (day) {
            case MONDAY, FRIDAY, SUNDAY -> {
                yield 6;
            }
            case TUESDAY -> {
                yield 7;
            }
            case THURSDAY, SATURDAY -> {
                yield 8;
            }
            case WEDNESDAY -> {
                yield 9;
            }
            default -> throw new IllegalStateException("invalid params day: " + day);
        };
        System.out.println(result);

        // Object 用法（jdk21）
//        Object obj = "A";
//        switch (obj) {
//            case String str -> System.out.println("字符串：" + str);
//            case Integer num -> System.out.println("数字：" + num);
//            case null -> throw new NullPointerException("obj is null");
//            default -> System.out.println("unknow error");
//        }
    }

    enum Day {
        SUNDAY,
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY;
    }
}
