package org.example.streams;
import java.util.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;

public class Test {
    static void main() {
        List<String> list1=Arrays.asList("Apple","Banana","Cherry");
        //From collections
        Stream<String> myStream=list1.stream();
        //From arrays
        String[] array={"apple","banana","cherry"};
        Stream<String> stream = Arrays.stream(array);
        //using Stream.of()
        Stream<Integer> integerStream=Stream.of(1,2,3);
        //Using iterate
        Stream<Integer> limit=Stream.iterate(0,n->n+1).limit(100);
        //Using generate
        Stream<Double> limit1=Stream.generate(()->Math.random()*100).limit(200);
//        System.out.println(limit);
//        System.out.println(limit1);
//        System.out.println(stream);
//        System.out.println(integerStream);
        System.out.println(stream.collect(Collectors.toList()));
        List<Integer> list = List.of(1,2,4,5,7,9,11,13,99);
        //1.find max no
        int max= list.stream().max(Integer::compareTo).orElse(0);
        System.out.println(max);

        //2.find min no
        int min= list.stream().min(Integer::compareTo).orElse(0);
        System.out.println(min);

        //3.even nos
        List<Integer> even =list.stream().filter(n->n%2==0)
                .toList();
        System.out.println(even);

        //4.odd nos
        List<Integer> odd =list.stream().filter(n->n%2!=0)
                .toList();
        System.out.println(odd);

        //5.find max possible no
        String maxNum= list.stream()
                .map(String::valueOf)
                .sorted((a,b)->(b+a).compareTo(a+b))
                .collect(Collectors.joining());
        System.out.println(maxNum);

        //6.find min possible no
        String minNum = list.stream()
                .map(String::valueOf)
                .sorted((a, b) -> (a + b).compareTo(b + a))
                .collect(Collectors.joining());
        System.out.println(minNum);

        //7.print elements greater than 9
        List<Integer> result= list.stream().
                filter(n->n>9)
                .collect(Collectors.toList());
        System.out.println(result);

        List<Integer> list2=List.of(1,7,5,0,8,0);
        //8.move all zeros to right

        List<Integer> res= Stream.concat(
                list2.stream().filter(n->n!=0),
                list2.stream().filter(n->n==0)
        )
                .collect(Collectors.toList());
        System.out.println(res);
        //9.move all zeroes to left
        List<Integer> res1= Stream.concat(
                list2.stream().filter(n->n==0),
                list2.stream().filter(n->n!=0)
        )
                .collect(Collectors.toList());
        System.out.println(res1);

        List<Integer> list3= List.of(-1,3,5,0,7,-6,4);

        //10.move all non negative numbers to right
        List<Integer> res2= Stream.concat(
                list3.stream().filter(n->n >=0),
                list3.stream().filter(n->n <0)
        )
        .collect(Collectors.toList());
        System.out.println(res2);

        //11.move all non negative nos to left
        List<Integer> res3= Stream.concat(
                list3.stream().filter(n->n<0),
                list3.stream().filter(n->n>=0)
        )
                .toList();
        System.out.println(res3);

        //12.sort in ascending order
        List<Integer> asc= list3.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(asc);

        //13.sort in descending order
        List<Integer> desc= list3.stream()
                .sorted((a,b)->b-a)
                .collect(Collectors.toList());
        System.out.println(desc);

        List<String> list4= Arrays.asList(
                "test","java","anshu","garima","vanshika","aditi","test","java","garima"
        );

        //14.sort elements in ascending order
        List<String> ascending= list4.stream().
                sorted().collect(Collectors.toList());
        System.out.println(ascending);

        //15.sort elements id descending order
        List<String> descending = list4.stream().
                sorted(Comparator.reverseOrder())
                //sorted((a,b)->b.compareTo(a))
                .collect(Collectors.toList());
        System.out.println(descending);

        //16.string with max length
        String maxLen= list4.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(maxLen);

        //17.String with min length
        String minLen= list4.stream()
                .min(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(minLen);

        //18.strings starting with g
        List<String> startsWithG= list4.stream()
                .filter(s->s.startsWith("g"))
                .collect(Collectors.toList());
        System.out.println(startsWithG);

        //19.add @epam.com to email
        List<String> emails= list4.stream()
                .map(s->s+"@epam.com")
                .collect(Collectors.toList());
        System.out.println(emails);

        //20.string with max vowels
        String maxVowels= list4.stream()
                .max(Comparator.comparingInt(s->countVowels(s)))
                .orElse("");
        System.out.println(maxVowels);

        //21.string with min Vowels
        String minVowels= list4.stream()
                .min(Comparator.comparingInt(s->countVowels(s)))
                .orElse("");
        System.out.println(minVowels);

        //22.convert list to map
        Map<String,Integer> map= list4.stream()
                .collect(Collectors.toMap(s->s,
                        s->s.length(),
                        (a,b)->a));
        System.out.println(map);

        //23.find duplicate elements
        Set<String> duplicates= list4.stream()
                .filter(s->Collections.frequency(list4,s)>1)
                .collect(Collectors.toSet());
        System.out.println(duplicates);

        //24.find unique elements
        List<String> unique= list4.stream()
                .filter(s->Collections.frequency(list4,s)==1)
                .toList();
        System.out.println(unique);

        //25.convert to uppercase
        List<String> upperCase= list4.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(upperCase);

    }


    private static int countVowels(String s){
        int cnt=0;
        for(char c: s.toLowerCase().toCharArray()){
            if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                cnt++;
            }
        }
        return cnt;
    }

}
