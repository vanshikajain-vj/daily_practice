package org.example.streams;
import java.util.*;
import java.util.stream.*;

public class StreamOperations {
    static void main() {
        List<Integer> list= List.of(1,2,2,3,5,8,6,8,0,9);
        //1.Find duplicate elements in a list using stream
        Set<Integer> duplicates= list.stream()
                .filter(n->Collections.frequency(list,n)>1)
                .collect(Collectors.toSet());
        System.out.println(duplicates);

        //2.remove duplicates
        List<Integer> unique= list.stream()
                .distinct()
                .toList();
        System.out.println(unique);

        //3.first non repeated character
        String str= "aabbcdde";

        Character result= str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream()
                .filter(e->e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(result);

        //4.frequency of each character
        Map<Character,Long> freq= str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(freq);

        //5.highest number
        int max= list.stream()
                .max(Integer::compare).get();
        System.out.println(max);

        //6.second highest number
        int secondLargest= list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(secondLargest);
    }
}
