package com.nb;

public class Main2 {
    public static void main(String[] args) {
        // 尝试使用 String 类
        String s = new String();

        // 看看最终加载 String 的是谁
        ClassLoader loader = String.class.getClassLoader();
        System.out.println("当前 String 类的加载器是: " + loader);
    }
}
