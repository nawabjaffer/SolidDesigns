package Multithreading.MultiSum;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class MillionSummer implements Callable<Long> {

    List<Integer> arr;
    int start, end;

    MillionSummer(List<Integer> arr, int start, int end) {
        this.arr = arr;
        this.start= start;
        this.end = end;
    }
    @Override
    public Long call() {

        Long sum = 0L;
        for(int i=start;i<end;i++)
        {
            sum+=arr.get(i);
        }
        System.out.println("Each Thread Sum = "+sum);
        return sum;
    }
}
