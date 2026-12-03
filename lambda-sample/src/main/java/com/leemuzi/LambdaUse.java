package com.leemuzi;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author 92058
 */
public class LambdaUse {

    /**
     * 匿名内部类方式使用
     */
    public void sortIgnoreCaseByAnonymousClasses() {
        String[] array = new String[]{"Apple", "Orange", "Banana", "Lemon"};
        Arrays.sort(array, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                String o1LowerCase = o1.toLowerCase();
                String o2LowerCase = o2.toLowerCase();
                return o1LowerCase.compareTo(o2LowerCase);
            }
        });
        for (String s : array) {
            System.out.println(s);
        }
    }

    /**
     * lambda函数方式使用
     */
    public void sortIgnoreCase() {
        String[] array = new String[]{"Apple", "Orange", "Banana", "Lemon"};
        Arrays.sort(array, (o1, o2) -> {
            String o1LowerCase = o1.toLowerCase();
            String o2LowerCase = o2.toLowerCase();
            return o1LowerCase.compareTo(o2LowerCase);
        });
        for (String s : array) {
            System.out.println(s);
        }
    }

    public void useLambdaDefineInterface(LambdaDefine lambdaDefine) {
        String s = lambdaDefine.lambdaInterfaceDefine();
        System.out.println(s);
        System.out.println("useLambdaDefineInterface");
    }

}
