package StreamsAndLambdas;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class StreamsClient {
    public static void main(String[] args) {
        List<Integer> l = List.of(2,7,3,4,6,6,10,1,9,8,9,12);
        // Collection : list
        // source data is list, and we have attached stream to you.
        // list.stream() will return Stream object to us
        // data flow is integer in this case & we can do data manipulations in stream object.
        Stream<Integer> stream = l.stream();
        // filter:  helps to filter the data based on the basis of some condition

        List<Integer> list =  stream
//                .filter(new EvenOddPredicate());
                .filter((x) ->
                {
                    System.out.println("Filtering: " + x);
                    return x % 2 == 0;
                })
                // To convert the data to another form then use map
                .map((x) -> {
                    System.out.println("Mapping: " + x);
                    return x * x;
                })
                // below method collects only unique data
                .distinct()
                .sorted((a,b) -> {
                    if(b<a)
                        return -1;
                    else
                        return 1;
                })
//        .collect(Collectors.toList());
                .toList();

        Set<Integer> set =  l
                    .stream()
                    .filter((x) ->
                    {
                        return x % 2 == 0;
                    })
                    .collect(Collectors.toSet());


        System.out.println(list);
        System.out.println(set);


        Optional<Integer> list2 =  l.stream()
                .filter((x) ->
                {
                    System.out.println("Filtering: " + x);
                    return x % 2 == 0;
                })
                // To convert the data to another form then use map
                .map((x) -> {
                    System.out.println("Mapping: " + x);
                    return x * x;
                })

                .distinct()
//                .sorted((a,b) -> {
//                    if(b<a)
//                        return -1;
//                    else
//                        return 1;
//                })
                .findFirst();

        System.out.println(list2);



    }






}
