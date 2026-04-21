package org.example.streams;

import java.util.*;
import java.util.stream.*;

public class StreamOperations {
    public static void main(String[] args) {

        //53. Given a list of integers, create a new list where each element is the sum of the corresponding elements from the start and end of the original list. If the original list has an odd number of elements, include the middle element as it is in the new list.
        List<Integer> list = Arrays.asList(1, 2, 3, 5, 1);

        List<Integer> result = IntStream.range(0, list.size() / 2)
                .map(i -> list.get(i) + list.get(list.size() - 1 - i))
                .boxed()
                .collect(Collectors.toList());

        if(list.size() %2 !=0){
            result.add(list.get(list.size()/2));
        }

        System.out.println(result);

        //54.Given alist of list,find words with len>3
        List<List<String>> data =Arrays.asList(
                Arrays.asList("raj","jiya","try","catch"),
                Arrays.asList("sun","goat","dog","cat"),
                Arrays.asList("keshav","vanshu","kashish")
        );

        List<String> answer = data.stream()
                .flatMap(List::stream)
                .filter(s->s.length()>3)
                .toList();
        System.out.println(answer);

        //55.Find the words with atleast one vowel
        List<String> names= Arrays.asList("vanshika","keshav","kashish","jiya","garima","toy","try");

        List<String> wordsWithVowel= names.stream()
                .filter(word->word.matches(".*[aeiou].*"))
                .toList();
        System.out.println(wordsWithVowel);

        //56.Count number of vowels in each word
        Map<String,Long> vowelCountMap =names.stream()
                .collect(Collectors.toMap(word->word,
                        word->word.chars()
                                .filter(c-> "aeiou".indexOf(c) !=-1)
                                        .count()
                                ));
        //57print frequency of words in the list

        Map<String,Long> vC=  names.stream()
                .collect(Collectors.groupingBy(
                        word->word,Collectors.counting()
                ));
        System.out.println(vC);
        System.out.println(vowelCountMap);

        //58. Given a list of strings, group the strings by their length and print the groups.
        Map<Integer, List<String>> grouped = names.stream()
                .collect(Collectors.groupingBy(word -> word.length()));
        System.out.println(grouped);


        //59. Given a list of strings, group the strings by their first character and count the number of strings in each group.
        Map<Character,Long> countByFirstChar= names.stream()
                .collect(Collectors.groupingBy(word->word.charAt(0),
                Collectors.counting()));
        System.out.println(countByFirstChar);

        //60. Given a list of strings, group the strings by their last character and find the longest string in each group.
        Map<Character,String> longestByLastChar = names.stream()
                .collect(Collectors.groupingBy(word->word.charAt(word.length()-1),
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(String::length)),
                                Optional::get
                        )));
        System.out.println(longestByLastChar);
    }
}