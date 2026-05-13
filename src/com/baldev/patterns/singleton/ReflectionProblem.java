package com.baldev.patterns.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionProblem {
    public static void main(String[] args) {
        DateUtil instance1 = DateUtil.getInstance();
        DateUtil instance2 = null;

        // make private constructor accessible via Reflection
        Constructor [] declaredConstructors = DateUtil.class.getDeclaredConstructors();
        for (Constructor constructor : declaredConstructors){
            constructor.setAccessible(true);
            try {
                instance2 = (DateUtil) constructor.newInstance();
                break;
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }

}
