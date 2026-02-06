package org.example;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

public class CollectionExample {

    public static void main(String[] args) {
        // final collections
        List<? extends Serializable> finalList = List.of("a", "b", 1, 2, 3);
        Set<String> finalSet = Set.of("A", "B", "C");
        Map<String, String> finalMap = Map.of("K1", "V1", "K2", "V2");

        // copy
        List<? extends Serializable> copyList = List.copyOf(finalList);

        // takeWhile 遇到不满足条件的第一个后，停止获取
        System.out.println("takeWhile: ");
        Stream.of("a", "b", "c", "d", "a", "b", "c", "d")
                .takeWhile(e -> !e.equals("c"))
                .forEach(System.out::print);

        // dropWhile 丢弃满足条件的元素
        System.out.println("dropWhile: ");
        Stream.of("a", "b", "c", "", "e", "f", "", "h", "i", "","k")
                .dropWhile(e -> e == null || e.isEmpty())
                .forEach(System.out::print);

        // ofNullable 如果提供的元素为null，则返回一个空流。不会报 NPE 异常
        System.out.println("ofNullable: ");
        List<Objects> nullList = null;
        Stream.ofNullable(nullList)
                .forEach(System.out::println);
        Stream.ofNullable(finalList)
                .forEach(System.out::println);
    }
}
