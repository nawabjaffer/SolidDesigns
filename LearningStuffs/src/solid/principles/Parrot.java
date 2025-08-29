package solid.principles;

public class Parrot extends Birds implements Flyable, Speakable {
    @Override
    public void fly() {
        System.out.println("flying medium");
    }

    @Override
    public void speak() {
        System.out.println("parrot speaking");
    }
}
