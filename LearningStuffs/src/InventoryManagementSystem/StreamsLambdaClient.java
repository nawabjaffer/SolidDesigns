package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StreamsLambdaClient {
    public static void main(String[] args) {
        List<Item> items =  new ArrayList<>();
        items.add(new Book(1,"rdpd",3000L,1,"Sas"));
        items.add(new Electronics(2,"Bulb", 1000L, 1, new Date()));
        items.add(new Clothing(3,"pants", 200L,2 , 1));

        //task1
        items.stream().map(Item::getId).forEach(System.out::println);
        items.stream().map(Item::getName).map(String::toLowerCase).forEach(System.out::println);
        items.stream().map(Item::getName).map(String::length).forEach(System.out::println);

        //task2
        items.stream().filter(a -> a.getPrice() > 1000).forEach(System.out::println);
        boolean b = items.stream().anyMatch((a -> a.getQuantity() == 0));
        boolean c = items.stream().allMatch((a -> a.getPrice() > 0));
        boolean d = items.stream().noneMatch((a -> a.getQuantity() < 0));

        //task 3

        List<String> result = items.stream()
                .filter((v) -> (v.getQuantity() > 0 && v.getPrice() > 1000))
                .map(Item::getName)
                .distinct()
                .sorted()
                .limit(5)
                .toList();

        //task 4
        Integer totalQuantity = items.stream().map(Item::getQuantity).reduce(0, Integer::sum);
        Item highPriceItem = items.stream().reduce((a, x) -> (a.getPrice() > x.getPrice())? a:x).get();
        Long highPrice = items.stream().map(Item::getPrice).reduce((a, x) -> Long.max(a, x)).get();
        items.stream().map(Item::getName).reduce("",(q, w) -> q+","+w);
        items.stream().map(Item::getName).reduce("",(q, w) -> q+","+w);



    }
}
