package org.example.designpatterns.abstractfactory;

public class MacCheckbox implements Checkbox{
    @Override
    public void check() {
        System.out.println("Checking mac checkbox");
    }
}
