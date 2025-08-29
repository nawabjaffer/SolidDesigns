package BehaviouralPattern.Strategy;

public class WalkPathCalculator  implements PathCalculatorStrategy {
    @Override
    public void findPath(String src, String dest) {
        System.out.println("Waling from "+src+ " to "+ dest);
    }
}
