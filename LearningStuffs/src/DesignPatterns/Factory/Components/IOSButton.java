package DesignPatterns.Factory.Components;

public class IOSButton implements Button {
    @Override
    public void render() {
        System.out.println("IOS Button");
    }

    @Override
    public void onClick() {
        System.out.println("IOS onCLick");
    }
}
