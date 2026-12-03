package com.leemuzi;

import java.util.Arrays;

/**
 * @author 92058
 */
public class LmzSampleApplication {
    public static void main(String[] args) {

        LambdaUse lambdaUse = new LambdaUse();

        /**
         * 1、lambda表达式基本应用测试
         */

        lambdaUse.sortIgnoreCase();

        /**
         * 2、函数是接口创建并通过lambda表达式方式使用
         */
        lambdaUse.useLambdaDefineInterface(() -> {
            return "lee";
        });


    }
}