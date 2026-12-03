package com.leemuzi;

import java.util.*;
import java.util.function.*;

public class Person {
    private final String name;
    private final int age;

    // 三个构造器：对应不同的构造器引用签名
    public Person() { this("无名", 0); }
    public Person(String name) { this(name, 0); }
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // ---- 实例方法 ----
    public String getName() { return name; }
    public int getAge() { return age; }

    // 接收者 + 一个参数
    public String greet(String prefix) { return prefix + name; }

    // 接收者 + 一个参数，返回新对象
    public Person withAge(int newAge) { return new Person(name, newAge); }

    // 接收者 + 另一个 Person
    public boolean isOlderThan(Person other) { return age > other.age; }

    // ---- 静态方法 ----
    public static Person of(String name, int age) { return new Person(name, age); }

    @Override public String toString() { return name + "(" + age + ")"; }
}