package com.leemuzi;

/**
 * @author 92058
 * @description
 */
@FunctionalInterface
public interface LambdaDefine {

    /**
     * 定义一个函数是接口
     */
    String lambdaInterfaceDefine();

    /**
     * 来自Object类中的方法，不会影响对函数式接口的判断
     */
    @Override
    boolean equals(Object obj);

    /**
     * JDK1.8之后可以创建default方法，接口中的default方法不会影响对函数式接口的判断
     */
    default void defaultMethodInInterface() {
        System.out.println("defaultMethodInInterface");
    }

    /**
     * JDK1.8之后可以创建static方法，接口中的static方法不会影响对函数式接口的判断
     */
    static void staticMethodInInterface() {
        System.out.println("staticMethodInInterface");
    }
}
