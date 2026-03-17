package org.example.designpatterns.abstractfactory;

public class MacButton implements  Button{
    @Override
    public void render() {
        System.out.println("Rendering in mac button");
    }
}
