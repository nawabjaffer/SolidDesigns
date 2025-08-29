package TaxCalculator.test;

import org.junit.Assert;
import org.junit.Test;
import TaxCalculator.main.TaxCalculator;

import java.util.HashMap;
import java.util.Optional;

public class TaxCalculatorTest {

    TaxCalculator taxCalculator = new TaxCalculator();

    HashMap<Long, Double> taxSlabs = generateTaxSlab();

    private static HashMap<Long, Double> generateTaxSlab() {

        HashMap<Long, Double> taxSlab = new HashMap<>();
        taxSlab.put(3_50_000L, 0.0);
        taxSlab.put(2_75_000L, 0.09);
        taxSlab.put(5_75_000L, 0.18);
        taxSlab.put(12_00_000L, 0.35);
        return taxSlab;
    }

    @Test
    public void testTaxableAmountForTwentyLakhs() {
        Long val = taxCalculator.calculateTotalTax("2000000", taxSlabs);
        Assert.assertEquals(Optional.of(523500L).get() ,val);
    }

    @Test
    public void testTaxableAmountForThirtySixLakhs() {
        Long val = taxCalculator.calculateTotalTax("3600000", taxSlabs);
        Assert.assertEquals(Optional.of(656250L).get() ,val);
    }

    @Test
    public void testTaxableAmountForOneCrore() {
        Long val = taxCalculator.calculateTotalTax("10000000", taxSlabs);
        Assert.assertEquals(Optional.of(1232250L).get() ,val);
    }

    @Test
    public void testTaxableAmountForThreeLakhsFiftyThousand() {
        Long val = taxCalculator.calculateTotalTax("350000", taxSlabs);
        Assert.assertEquals(Optional.of(63000L).get() ,val);
    }

    @Test
    public void testTaxableAmountForThreeLakhsSixtyThousand() {
        Long val = taxCalculator.calculateTotalTax("360000", taxSlabs);
        Assert.assertEquals(Optional.of(64800L).get() ,val);
    }

    @Test
    public void testTaxableAmountForFiveLakhs() {
        Long val = taxCalculator.calculateTotalTax("500000", taxSlabs);
        Assert.assertEquals(Optional.of(90000L).get() ,val);
    }

    @Test
    public void testTaxableAmountForZero() {
        Long val = taxCalculator.calculateTotalTax("0", taxSlabs);
        Assert.assertEquals(Optional.of(0L).get() ,val);
    }

}
