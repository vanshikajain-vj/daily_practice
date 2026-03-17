package org.example.designpatterns.abstractfactory;

public class WindowCheckbox implements Checkbox{
    @Override
    public void check() {
        System.out.println("Checking windows checkbox");
    }
}
