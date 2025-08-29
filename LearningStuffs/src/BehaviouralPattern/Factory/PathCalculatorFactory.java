package BehaviouralPattern.Factory;

import BehaviouralPattern.Strategy.BikePathCalculator;
import BehaviouralPattern.Strategy.CarPathCalculator;
import BehaviouralPattern.Strategy.PathCalculatorStrategy;
import BehaviouralPattern.Strategy.TruckPathCalculator;
import BehaviouralPattern.Strategy.VehicleMode;
import BehaviouralPattern.Strategy.WalkPathCalculator;

public class PathCalculatorFactory {


    public static PathCalculatorStrategy getPathCalculatorFactory(VehicleMode mode) {
        if(mode.equals(VehicleMode.CAR)) {
            return new CarPathCalculator();
        }
        else if(mode.equals(VehicleMode.TRUCK)) {
            return new TruckPathCalculator();
        }
        else if(mode.equals(VehicleMode.BIKE)) {
            return new BikePathCalculator();
        }
        else {
            return new WalkPathCalculator();
        }
    }
}
