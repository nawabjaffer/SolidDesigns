package solid.principles;

import java.util.ArrayList;
import java.util.List;

public class BirdServiceImpl implements BirdService{
    private List<Birds> birds;

    public BirdServiceImpl() {
        addAllBirds();
    }

    @Override
    public void addAllBirds() {
        birds = new ArrayList<>();
        Penguin penguin = new Penguin();
        Eagle eagle = new Eagle();
        Parrot parrot = new Parrot();
        this.birds.add(eagle);
        this.birds.add(parrot);
        this.birds.add(penguin);

    }

    @Override
    public List<Birds> getAllBirds() {
        return birds;
    }

}
