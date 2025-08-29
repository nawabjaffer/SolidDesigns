package BehaviouralPattern.Strategy;

import BehaviouralPattern.Factory.PathCalculatorFactory;

public class GoogleMaps {


    void findPath(String src, String dest, VehicleMode mode) {
        PathCalculatorStrategy pathCalculatorStrategy = PathCalculatorFactory.getPathCalculatorFactory(mode);
        pathCalculatorStrategy.findPath(src,dest);
    }
}
