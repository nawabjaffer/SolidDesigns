package TaxCalculator.main;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;

public class TaxCalculator {

    public static void main(String[] args) {
        System.out.println("Enter your amount for calculating the taxable amount");
        String sal = new Scanner(System.in).nextLine();
        HashMap<Long, Double> taxSlab = new TaxCalculator().generateTaxSlab();
        System.out.println(new TaxCalculator().calculateTotalTax(sal, taxSlab));

    }

    private HashMap<Long, Double> generateTaxSlab() {

        LinkedHashMap<Long, Double> taxSlab = new LinkedHashMap<>();
        taxSlab.put(3_50_000L, 0.0);
        taxSlab.put(2_75_000L, 0.09);
        taxSlab.put(5_75_000L, 0.18);
        taxSlab.put(12_00_000L, 0.35);
        return taxSlab;
    }

    public Long calculateTotalTax(String sal, HashMap<Long, Double> taxSlab) {
        long result = 0L;
        Long amount = Long.valueOf(sal);
        List<Long> taxRange =  taxSlab.keySet().stream().toList();
        for(Long key : taxRange) {
           if(key.equals(taxRange.get(taxRange.size()-1))) {
               result += ((long) (amount * taxSlab.get(key)));
               break;
           }
           if(amount > key) {
               amount = amount - key;
               result += (long) (key * taxSlab.get(key));
           } else {
               if(amount == 0) break;
               result += (long) (amount * taxSlab.get(key));
               amount = 0L;
           }
        }
        return result;
    }

}
