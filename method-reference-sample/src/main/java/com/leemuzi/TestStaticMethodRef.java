package com.leemuzi;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * 方法引用总共有四种形式
 * 类名::静态方法
 * 类名::实例方法
 * 对象::实例方法
 * 类名::new
 */
public class TestStaticMethodRef {

    /**
     * 调用类的静态方法
     */
    public void testStaticMethodRef1() {
        /**
         * 匿名内部类形式
         */
        Predicate<Integer> p1 = new Predicate<>() {
            @Override
            public boolean test(Integer integer) {
                return TestUtil.isBiggerThan3(integer);
            }
        };

        /**
         * lambda形式
         */
        Predicate<Integer> p2 = (integer) -> TestUtil.isBiggerThan3(integer);

        /**
         * Method Reference形式
         */
        Predicate<Integer> p3 = TestUtil::isBiggerThan3;


        System.out.println("p3 : " + p3.test(2));
    }

    /**
     * 调用传入的实例参数的方法
     */
    public void testInstanceMethodRef1() {
        //匿名类
        BiFunction<Student, String, String> f1 = new BiFunction<Student, String, String>() {
            @Override
            public String apply(Student student, String s) {
                return student.getStatus(s);
            }
        };

        //lambda
        BiFunction<Student, String, String> f2 = (student, s) -> student.getStatus(s);

        //method reference
        BiFunction<Student, String, String> f3 = Student::getStatus;

        System.out.println(getStudentStatus(new Student("erGouWang", 18), "study", f3));
    }
    private String getStudentStatus(Student student, String action, BiFunction<Student, String, String> biFunction) {
        return biFunction.apply(student, action);
    }


    /**
     * 对象::实例方法
     */
    public void testInstanceMethodRef2() {
        TestUtil utilObj = new TestUtil();
        //匿名类
        Consumer<Student> c1 = new Consumer<Student>() {
            @Override
            public void accept(Student student) {
                utilObj.printDetail(student);
            }
        };

        //Lambda表达式
        Consumer<Student> c2 = student -> utilObj.printDetail(student);

        //方法引用
        Consumer<Student> c3 = utilObj::printDetail;

        //使用
        consumeStudent(new Student("erGouWang", 18), c3);
    }

    private void consumeStudent(Student student, Consumer<Student> consumer) {
        consumer.accept(student);
    }

    /**
     * 调用类的构造方法
     */
    public void testConstructorMethodRef() {
        BiFunction<String, Integer, Student> s1 = new BiFunction<String, Integer, Student>() {
            @Override
            public Student apply(String name, Integer age) {
                return new Student(name, age);
            }
        };

        //lambda表达式
        BiFunction<String, Integer, Student> s2 = (name, age) -> new Student(name, age);

        //对应的方法引用
        BiFunction<String, Integer, Student> s3 = Student::new;

        //使用
        System.out.println(getStudent("cuiHuaNiu", 20, s3).toString());
    }

    private Student getStudent(String name, int age, BiFunction<String, Integer, Student> biFunction) {
        return biFunction.apply(name, age);
    }




}

