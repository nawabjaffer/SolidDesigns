package solid.principles;

public class Penguin extends Birds implements Danceable{
    @Override
    public void dance() {
        System.out.println("Penguin will dance");
    }
}
