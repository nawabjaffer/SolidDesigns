package DesignPatterns.Factory.Components;

public class IOSTextField implements TextField {
    @Override
    public void onRender() {
        System.out.println("IOS TextField");
    }

    @Override
    public void onChange() {
        System.out.println("IOS TextField onChange");
    }
}
