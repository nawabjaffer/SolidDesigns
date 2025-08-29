package DesignPatterns.Factory;

import DesignPatterns.Factory.Components.AndroidButton;
import DesignPatterns.Factory.Components.Button;
import DesignPatterns.Factory.Components.IOSTextField;
import DesignPatterns.Factory.Components.TextField;

public class AndroidUIFactory implements UIComponentFactory {
    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public TextField createTextField() {
        return new IOSTextField();
    }
}
