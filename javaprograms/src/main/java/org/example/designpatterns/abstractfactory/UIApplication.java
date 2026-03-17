package org.example.designpatterns.abstractfactory;

public class UIApplication {
    static void main() {
        GUIFactory factory= new MacFactory();
        Button button =factory.createButton();
        Checkbox checkbox= factory.createCheckbox();

        button.render();
        checkbox.check();
    }
}
