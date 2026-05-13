package com.baldev.patterns.singleton;

import java.io.Serial;
import java.io.Serializable;

/**
 * STEPS TO MAKE CLASS SINGELTON
 * 1. Mark the constructor as private
 * 2. Define static method to return the instance of the same class
 * 3. Define the static member of same class type in class
 */

public class DateUtil implements Serializable, Cloneable {

    public static final long serialVersionUID = 1L;

     //this is Lazy initialization
    // here we need to use volatile keyword to avoid any issues in multi threaded env
    private static volatile DateUtil instance;

    // Eager initialization
    // Use this, when you're sure that your object is going to be used at least once
//    private static DateUtil instance = new DateUtil();

    // other way for eager initialzation
//    static {
//        instance = new DateUtil();
//    }

    private DateUtil() {}

    // here we can specify any method name, but getInstance is convention to use for singleton classes
    // this method is for lazy initialization
    // we have to make this method threa-saf with synchronized as multiple threads can create multiple objects if they
    // try to access this method at the same time
    // synchronized make sures that this method will be accessed by only one thread at a time
    // we can use synchronized with method or we can use synchronized block
    // 1. synchronized with method
    public static synchronized DateUtil getInstance() {
        if (instance == null) {
            instance = new DateUtil();
        }
        return instance;
    }

    // 2. synchronized block
    // here I have added extra null guard before synchronized block
    // to avoid unnecessary locking on this method for each call
    // we only need to lock this method one new object is created
    // this will improve the performance
    public static  DateUtil getInstance2() {
        if(instance == null) {
            synchronized (DateUtil.class) {
                if (instance == null) {
                    instance = new DateUtil();
                }
            }
        }
        return instance;
    }

    // for eager initialization
//    public static synchronized DateUtil getInstance3() {
//        return instance;
//    }


    // this is helpful, because when we deserialize same object it will create the new one and if we
    // compare it with the original one then it will give false
    // but if we use readResolve then it will not create new object during deserialization, instead
    // returns the same one
    @Serial
    protected Object readResolve(){
        return instance;
    }

    // we don't want our child class to clone its parent class for singleton
    // we siply need to override the clone method from Cloneable interface
    // and throw exception
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
}
