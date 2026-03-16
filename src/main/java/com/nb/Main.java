package com.nb;

public class Main {
    public static void main(String[] args) throws Exception {
        MyClassLoader myLoader = new MyClassLoader();
        System.out.println("--- 测试开始 ---");
        // 我们强行要求 MyClassLoader 去加载 TargetClass
        Class<?> clazz = myLoader.loadClass("com.nb.TargetClass");

        System.out.println("--- 测试结束 ---");
        System.out.println("TargetClass 最终的类加载器: " + clazz.getClassLoader());
    }
}