package Multithreading.MultiSum;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MillionChunkzProblem {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int n=1_000_000;

        List<Integer> arr = new CopyOnWriteArrayList<>();
        Long totalSum = 0L;
        for(int i=0;i<n;i++) {
            arr.add(i%100);
        }

        int numOfCores = Runtime.getRuntime().availableProcessors();
        System.out.println("numOfCores "+ numOfCores);
        int chunkSize = n/numOfCores;
        System.out.println("chunk size"+ chunkSize);

        ExecutorService es = Executors.newFixedThreadPool(numOfCores);

        List<Future<Long>> sumFuture = new ArrayList<>();

        for(int i= 0; i<numOfCores; i++)
        {
            MillionSummer tempTask = new MillionSummer(arr,i*chunkSize, (i+1)*chunkSize);
            Future<Long> future = es.submit(tempTask);
            sumFuture.add(future);
        }

        for(Future<Long> s : sumFuture) {
            totalSum+=s.get();
        }

        System.out.println("Total Sum "+ totalSum);

    }

}
