package BehaviouralPattern.Strategy;

public class StrategyClient {

    public static void main(String[] args) {
        GoogleMaps gm= new GoogleMaps();
        gm.findPath("source", "Dest", VehicleMode.CAR);
    }

}
