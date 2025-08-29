package DesignPatterns.Factory;

public class Android extends Platform{

    @Override
    public UIComponentFactory createUIComponentFactory() {
        return new AndroidUIFactory();
    }
}
