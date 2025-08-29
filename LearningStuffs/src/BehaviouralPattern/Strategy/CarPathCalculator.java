package BehaviouralPattern.Strategy;

public class CarPathCalculator  implements PathCalculatorStrategy {
    @Override
    public void findPath(String src, String dest) {
        System.out.println("Moving Car from "+src+ " to "+ dest);
    }
}
