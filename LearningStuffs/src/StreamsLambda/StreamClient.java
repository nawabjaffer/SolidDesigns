package StreamsLambda;

import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamClient {

    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,4,5,6,6,8);

        boolean b = list.stream().allMatch((d) -> (d % 2 == 0));
        //        Stream.Builder.
//        list.stream().collect() terminal
//        list.stream().findFirst() terminal
//        list.stream().map() non terminal
//        list.stream().reduce() terminal
//        list.stream().distinct() non terminal
//            list.stream().collect(Collectors.joining(","));

        IntFunction<Integer> square = x -> x * x;
        System.out.println(square.apply(5)); // Output: ?




        BinaryOperator<Integer> addition = (x, y) -> x + y;
        System.out.println(addition.apply(10, 20)); // Output: ?




        Function<Integer, Integer> increment = x -> x + 1;
        System.out.println(increment.apply(7)); // Output: ?

//        Comparator comparator = (s1, s2) -> Integer.compare(s2.length(), s1.length());
//        Comparator comparator = (s1, s2) -> s2.length() - s1.length();
//        Comparator comparator = Comparator.comparingInt(String::length).reversed();


    }
}

/*
* terminal operation allMatch. noneMatch. anyMatch, collect, forEach,
*
* */