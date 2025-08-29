package BehaviouralPattern.Strategy;

public class TruckPathCalculator implements PathCalculatorStrategy {
    @Override
    public void findPath(String src, String dest) {
        System.out.println("Moving Truck from "+src+ " to "+ dest);
    }
}
