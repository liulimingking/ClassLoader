package com.nb;

public class MyClassLoader extends ClassLoader {

    @Override
    public Class<?> loadClass(String name) throws ClassNotFoundException {
        System.out.println(">> MyClassLoader 接到任务，准备加载: " + name);

        // super.loadClass 内部实现了双亲委派逻辑：先找父加载器，父加载器找不到才自己找
        Class<?> clazz = super.loadClass(name);

        System.out.println("<< MyClassLoader 完成任务: " + name + "。实际真正加载它的类加载器是: " + clazz.getClassLoader());
        return clazz;
    }
}
