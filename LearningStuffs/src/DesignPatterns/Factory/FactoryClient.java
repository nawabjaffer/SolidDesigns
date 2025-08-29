package DesignPatterns.Factory;

import java.util.Scanner;

public class FactoryClient {

    public static void main(String[] args) {

//        Platform  pf_and = new Android();
//        pf_and.createButton();
//        pf_and.createTextField();
//
//        Platform pf_ios = new IOS();
//        pf_ios.createButton();
//        pf_ios.createTextField();

        String platformName = new Scanner(System.in).nextLine();
        Platform pf = PlatformFactory.getPlatformFactory(platformName);
        UIComponentFactory uiComponentFactory = pf.createUIComponentFactory();
        uiComponentFactory.createButton();
        uiComponentFactory.createTextField();


    }
}
