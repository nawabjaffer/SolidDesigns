package Multithreading.Scrapping;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class WebScrapperClient {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<String> urls = new ArrayList<>();

        for(int i =0; i< 100; i++)
        {
            urls.add("http://www.abc.com/page-"+i);
        }


        ExecutorService es = Executors.newFixedThreadPool(10);
        ExecutorService es1 = Executors.newCachedThreadPool();

        long startTime = System.currentTimeMillis();
        webScrapping(urls, es);
        long endTime = System.currentTimeMillis();

        System.out.println("Fixed Thread Pool Size = "+ (endTime-startTime));


        startTime = System.currentTimeMillis();
        webScrapping(urls, es1);
        endTime = System.currentTimeMillis();
        System.out.println("Cached Thread Pool Size = "+ (endTime-startTime));

    }

    public static void webScrapping(List<String> urls, ExecutorService es) throws ExecutionException, InterruptedException {

        List<Future<Void>> scrappedUrls = new ArrayList<>();
        for(String url : urls)
        {
            WebScrap ws = new WebScrap(url);
            scrappedUrls.add(es.submit(ws));
        }

        for ( Future<Void> futureUrl : scrappedUrls){
            futureUrl.get();
        }

    }
}
