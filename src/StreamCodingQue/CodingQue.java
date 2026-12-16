package StreamCodingQue;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CodingQue {
    public static  void main(String[] a) {
        List<String> fruits= Arrays.asList("ddff","apple"," ","12345678900","banana","orange","berry","strawberry","kiwi","berry","kiwi");

        /*Convert to uppercase and print in sorted order*/
      /*  fruits.stream()
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);

       */


        /*Elements whose length is >5*/
       /* fruits.stream()
                .filter(s->s.length()>5)
                .forEach(System.out::println);

        */

        /*Remove duplicate from list*/
      /*  fruits.stream()
                .distinct()
                .forEach(System.out::println);

       */

        /*List of string having particular word*/
      /* List<String> kiwi= fruits.stream()
                .filter(s->s.contains("w"))
               .toList();
       System.out.println(kiwi);
    */
        /*Remove the string starting with particular letter*/
        /*
        fruits.stream()
                .filter(s->!s.startsWith("k"))
                .forEach(System.out::println);
        */

        /*Return the first element starting with particular letter*/
       /* Optional<String> opt= fruits.stream()
                .filter(s->s.startsWith("s"))
                .findFirst();
        opt.ifPresent(System.out::println);
        */


        /*Get the length of each element*/
        /*fruits.stream()
                .map(s->
                        s+" "+s.length())
                .forEach(System.out::println);

         */

    /*Sort the elements in ascending and descending order by their length*/
        /*fruits.stream()
//                .sorted((o1, o2) -> ((Integer)o2.length()).compareTo(o1.length()))
                .sorted(Comparator.comparing(String::length).reversed())
                .forEach(System.out::println);
                */



        /*Find the longest length in the list*/
       /*Optional<String> opt= fruits.stream()
                .max(Comparator.comparing(String::length));

       opt.ifPresent(System.out::println);
       */

        /*Elements having vowels*/
       /* fruits.stream()
                .filter(s->s.matches(".*[aeiou].*"))
                .forEach(System.out::println);
        */

        /*Convert list of streams into single string seprated by ,*/
       /*String s= fruits.stream()
                .collect(Collectors.joining(","));

       System.out.println(s);
       */

        /*reverse each element and store in a list*/
       /* List<StringBuffer> rev=
                fruits.stream()
                        .map(s->new StringBuffer(s).reverse())
                        .toList();

        System.out.println(rev);
        */

        /*Remove the string which are empty or null*/
       /* fruits.stream()
                .filter(s->s!=null && !s.isBlank())
                .forEach(System.out::println);

        */

        /*------------Advance------------*/

        /*Group the list by their first character*/
      /* Map<Character,List<String>> res= fruits.stream()
               .filter(s-> s!=null && !s.isBlank())
                .collect(Collectors.groupingBy(s->s.charAt(0)));

       res.forEach((key,val)->
               System.out.println(key+" "+val));
               */
       /*Group by element length*/
      /*  Map<Integer,List<String>> res= fruits.stream()
                .filter(s-> s!=null && !s.isBlank())
                .collect(Collectors.groupingBy(String::length));

        res.forEach((key,val)->
                System.out.println(key+" "+val));

       */

        /*Partition the element with vowels and non vowels element*/
        /*Map<Boolean,List<String>> res= fruits.stream()
                .collect(Collectors.partitioningBy(s->s.matches(".*[aeiou].*")));
        System.out.println(res);
        */

        /*Element excluding digits*/
        /*List<String> withDigits= Arrays.asList("123","abc","asj6","asdasd");
        withDigits.stream().
                filter(s->!s.matches(".*[0-9].*"))
                .forEach(System.out::println);

         */

        /*String length is >10 if not present throw exception*/
        /*fruits.stream()
                .filter(s->s.length()>10)
                .map(s->{
                    System.out.println(s);
                    return s;
                })
                .findAny()
                .orElseThrow(()->new NoSuchElementException("No element"));

         */

        IntStream.range(0,fruits.size())
                .mapToObj(i->fruits.get(fruits.size()-1-i))
                .forEach(System.out::println);


    }
}
