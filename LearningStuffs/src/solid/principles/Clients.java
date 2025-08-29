package solid.principles;

import java.util.ArrayList;
import java.util.List;

public class Clients {

    public static void main(String[] args) {
//      flyableBirds.add(penguin); not possible this is liskovs substitution
        BirdService birdService = new BirdServiceImpl();
        BirdsController birdsController = new BirdsController(birdService);
        birdsController.getAllBirds();

    }
    public static void printFlyingBirds(List<Flyable> flyingBirds) {
        for(Flyable b: flyingBirds) {
            b.fly();
        }
    }

    public static void printAllBirds(List<Birds> allBirds) {
        for(Birds b: allBirds) {
            System.out.println(b.getName());
        }
    }
}
