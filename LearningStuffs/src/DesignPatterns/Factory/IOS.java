package DesignPatterns.Factory;

public class IOS extends Platform{

    @Override
    public UIComponentFactory createUIComponentFactory() {
        return new IOSUIFactory();
    }
}
