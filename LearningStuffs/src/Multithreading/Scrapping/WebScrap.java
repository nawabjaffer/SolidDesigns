package Multithreading.Scrapping;

import java.util.concurrent.Callable;

public class WebScrap implements Callable<Void> {

    String url;

    WebScrap(String url) {
        this.url = url;
    }

    void scrapUrl(String url) throws InterruptedException {
        System.out.println("Scrapping Url...."+ url);
        Thread.sleep(1000);

    }
    @Override
    public Void call() throws Exception {
        scrapUrl(url);
        return null;
    }
}
