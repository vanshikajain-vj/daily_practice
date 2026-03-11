package org.example.singletonpattern;

public class BreakSingletonUsingCloning {

    public static void main(String[] args) throws CloneNotSupportedException {

        Singleton originalSingletonInstance = Singleton.getInstance();

        Singleton clonedInstance =
                (Singleton) originalSingletonInstance.clone();



        System.out.println(originalSingletonInstance.hashCode());
        System.out.println(clonedInstance.hashCode());
    }
}
