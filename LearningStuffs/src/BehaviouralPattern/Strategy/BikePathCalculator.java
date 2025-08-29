package BehaviouralPattern.Strategy;

public class BikePathCalculator  implements PathCalculatorStrategy {
    @Override
    public void findPath(String src, String dest) {
        System.out.println("Moving Bike from "+src+ " to "+ dest);
    }
}
