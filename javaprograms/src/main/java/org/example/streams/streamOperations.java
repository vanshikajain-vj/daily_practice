package org.example.streams;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamOperations {
    static void main() {
        //26.Find duplicate elements
        List<Integer> list= Arrays.asList(1,2,3,2,4,1,5);
        Set<Integer> set= new HashSet<>();
        Set<Integer> duplicates= list.stream().
                filter(n->!set.add(n))
                .collect(Collectors.toSet());
        System.out.println(duplicates);

        //27.Find freq of each character in a string
        String str="aabcc";
        Map<Character,Long> freq= str.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(freq);

        //28.Reverse a string
        String reversed = str.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .reduce("", (a, b) -> b + a);
        System.out.println(reversed);

        //29.sort a list of integers in descending order
        List<Integer> sorted=list.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(sorted);

        //30.find second highest no in a list
        Integer second= list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(second);

        //31.find min no in a list
        Integer min=list.stream()
                .min(Integer::compareTo)
                .orElse(null);
        System.out.println(min);

        //32.find the longest string in a list
        List<String> list1 = Arrays.asList("cat","dog","frog","lion","tiger");

        String longest = list1.stream()
                .max(Comparator.comparing(String::length))
                .orElse(null);
        System.out.println(longest);

        //33.find shortest string in a list
        String shortest= list1.stream()
                .min(Comparator.comparing(String::length))
                .orElse(null);
        System.out.println(shortest);

        //34.Count occurences of each element in a list
        Map<Integer,Long> countMap= list.stream()
                .collect(Collectors.groupingBy(n->n,Collectors.counting()));
        System.out.println(countMap);

        //35.Partition nos into even and odd
        Map<Boolean,List<Integer>> result= list.stream()
                .collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(result);

        //36.convert list of strings to uppercase
        List<String> upper= list1.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(upper);

        //37.merge two lists using streams
        List<String> list2= Arrays.asList("vanshu","pihu","keshav","kashish");
        List<String> merged= Stream.concat(list1.stream(),list2.stream())
                .collect(Collectors.toList());
        System.out.println(merged);

        //38.get top 3 highest nos from list
        List<Integer> top3= list.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
        System.out.println(top3);

        //39.group strings by their length
        Map<Integer,List<String>> map= merged.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(map);

        //40.find common elements between two lists
        List<String> common= merged.stream()
                .filter(list2::contains)
                .toList();
        System.out.println(common);

    }

}
