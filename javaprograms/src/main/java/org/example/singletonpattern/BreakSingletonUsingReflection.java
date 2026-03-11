package org.example.singletonpattern;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class BreakSingletonUsingReflection {
    public BreakSingletonUsingReflection()  {
    }

    static void main() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException {
        Singleton originalSingletonInstance=Singleton.getInstance();
        Singleton duplicateSingletonInstance=Singleton.getInstance();
        System.out.println(originalSingletonInstance.hashCode()+ ":"+ duplicateSingletonInstance.hashCode());


        //reflection
        Class<?> singletonClass= Class.forName("org.example.Singleton.Singleton");
        Constructor<Singleton> constructor= (Constructor<Singleton>) singletonClass.getDeclaredConstructor();
        constructor.setAccessible(true);

        Singleton brokenSingletonUsingReflection=  constructor.newInstance();
        System.out.println(brokenSingletonUsingReflection.hashCode());



    }




}
