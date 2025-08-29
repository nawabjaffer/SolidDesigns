package DesignPatterns.Factory.Components;

public class AndroidTextField implements  TextField {
    @Override
    public void onRender() {
        System.out.println("Android TextField");
    }

    @Override
    public void onChange() {
        System.out.println("Android TextField onChange");
    }
}
