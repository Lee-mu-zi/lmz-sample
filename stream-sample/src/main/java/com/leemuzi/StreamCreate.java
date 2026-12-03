package com.leemuzi;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * @author lee
 */
public class StreamCreate {

    /**
     * 使用Stream.of创建流
     */
    public void createByStreamOf() {
        Stream<String> strs = Stream.of("A", "B", "C", "D");
        strs.forEach(System.out::println);
    }

    /**
     * 基于数组或Collection创建流
     */
    public void createByCollection() {
        List<String> list = Arrays.asList("A", "B", "C");
        list.stream().forEach(System.out::println);
    }

    /**
     * 基于Supplier创建流
     */
    public void createBySupplier() {
        Stream.generate(new Supplier<Integer>() {
            int n = 0;
            @Override
            public Integer get() {
                n++;
                return n;
            }
        });
    }

    /**
     *
     */
    public void createByOthers() {

    }

}

