package DesignPatterns;

public class Client {

    public static void main(String[] args) {
        Bird b = new Sparrow();
         ((Sparrow)b).fly();
         b.walk();
    }
}
