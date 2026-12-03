package com.leemuzi;

import java.util.function.Function;

public class MethodReferenceApplication {
    public static void main(String[] args) {

        TestStaticMethodRef ref = new TestStaticMethodRef();

        ref.testStaticMethodRef1();

        ref.testInstanceMethodRef1();

        Function<String, Integer> function = Integer::parseInt;
    }
}