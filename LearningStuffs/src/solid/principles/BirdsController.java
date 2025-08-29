package solid.principles;

import java.util.List;

public class BirdsController {

    private BirdService birdService;
    public BirdsController(BirdService birdService) {
        this.birdService = birdService;
    }

    public List<Birds> getAllBirds() {
        birdService.getAllBirds();
    }


}
