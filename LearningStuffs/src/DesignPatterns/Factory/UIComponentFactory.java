package DesignPatterns.Factory;

import DesignPatterns.Factory.Components.Button;
import DesignPatterns.Factory.Components.TextField;

public interface UIComponentFactory {
    public  Button createButton();
    public TextField createTextField();
}
