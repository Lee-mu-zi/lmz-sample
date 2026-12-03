package com.leemuzi;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class StreamOperation {

    /**
     * 转换为其他类型流
     */
    public void streamMap() {
        // 转为流
        Stream.of("  Apple ", " pear ", " ORANGE", " BaNaNa ")
                // 转为去除前后空格的流
                .map(String::trim)
                // 转为变为小写的流
                .map(String::toLowerCase)
                .forEach(System.out::println);
    }

    /**
     * 流过滤
     */
    public void streamFilter() {
        // 转为流
        Stream.of("  Apple ", " pear ", " ORANGE", " BaNaNa ")
                .map(String::trim)
                .filter("Apple"::equalsIgnoreCase)
                .forEach(System.out::println);
    }

    /**
     * reduce
     */
    public void streamReduce() {
        int s = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9).reduce(1, (acc, n) -> acc * n);
        System.out.println(s); // 362880

        // 按行读取配置文件:
        List<String> props = List.of("profile=native", "debug=true", "logging=warn", "interval=500");
        Map<String, String> map = props.stream()
                // 把k=v转换为Map[k]=v:
                .map(kv -> {
                    String[] ss = kv.split("\\=", 2);
                    return Map.of(ss[0], ss[1]);
                })
                // 把所有Map聚合到一个Map:
                .reduce(new HashMap<String, String>(), (m, kv) -> {
                    m.putAll(kv);
                    return m;
                });
        // 打印结果:
        System.out.println(map);
        map.forEach((k, v) -> {
            System.out.println(k + " = " + v);
        });
    }

    /**
     * 转换为List
     */
    public void streamToList() {
        Stream<String> stream = Stream.of("Apple", "", null, "Pear", "  ", "Orange");
        List<String> list = stream.filter(s -> s != null && !s.isBlank()).collect(Collectors.toList());
        list.forEach(System.out::println);
    }

    /**
     * 转换为Array
     */
    public void streamToArray() {
        List<String> list = List.of("Apple", "Banana", "Orange");
        String[] array = list.stream().toArray(String[]::new);
    }

    /**
     * 转换为map
     */
    public void streamToMap() {
        Stream<String> stream = Stream.of("APPL:Apple", "MSFT:Microsoft");
        Map<String, String> map = stream.collect(Collectors.toMap(s -> s.substring(0, s.indexOf(':')), s -> s.substring(s.indexOf(':'))));
        System.out.println(map);
    }

    /**
     * 分组输出
     */
    public void streamGroup() {
        List<String> list = List.of("Apple", "Banana", "Blackberry", "Coconut", "Avocado", "Cherry", "Apricots");
        Map<String, List<String>> collect = list.stream().collect(Collectors.groupingBy(s -> s.substring(0, 1), Collectors.toList()));
        System.out.println(collect);
    }

    /**
     * 排序输出
     */
    public void streamSorted() {
        List<String> stream = List.of("Orange", "apple", "Banana");
        List<String> list = stream.stream().sorted().collect(Collectors.toList());
        list.forEach(System.out::println);
    }

    /**
     * 去重操作
     */
    public void streamDistinct() {
        Stream<String> stream = Stream.of("Orange", "apple", "Banana", "Orange");
        List<String> list = stream.distinct().collect(Collectors.toList());
        list.forEach(System.out::println);
    }

    /**
     * 截取
     */
    public void steamLimit() {
        List<String> list = Stream.of("Orange", "apple", "Banan", "Orange").limit(3).collect(Collectors.toList());
        list.forEach(System.out::println);
    }

    /**
     * 合并
     */
    public void streamConcat() {
        Stream<String> stream1 = Stream.of("A", "B", "C");
        Stream<String> stream2 = Stream.of("D", "E");
        Stream<String> concat = Stream.concat(stream1, stream2);
        concat.forEach(System.out::println);
    }


}

