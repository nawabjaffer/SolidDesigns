package solid.principles;

public class Eagle extends Birds implements Flyable {


    @Override
    public void fly() {
        System.out.println("flying high");
    }
}
