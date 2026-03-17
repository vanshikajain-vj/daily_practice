package org.example.designpatterns.abstractfactory;

public class WindowButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering windows button");
    }
}
