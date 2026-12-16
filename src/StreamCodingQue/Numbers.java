package StreamCodingQue;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Numbers {

    public static void main(String args[]) {
        List<Integer> nums = Arrays.asList(10, 20, 20,30,40,30,33, 44, 55, 66, 70, 80, 97, 100);
        List<Integer> smallList=Arrays.asList(1,2,3,4);
        int[] arr = new int[]{10, 20, 33, 44, 55, 66, 70, 80, 97, 100};
        List<List<Integer>> arr2d =Arrays.asList(Arrays.asList(1,2,3),Arrays.asList(4,5,6));

        /*find the odd and even numbers*/
        /*nums.stream()
                .filter(s->s%2==0)
                .forEach(System.out::println);

         */
        /*Get the odd or even from particular stream*/
        /*IntStream.range(0,50)
                .filter(s->s%2==0)
                .forEach(System.out::println);

         */

        /*Sort the list in desc or asc order*/
            /*nums.stream()
                .sorted((a,b)->b-a)
                .forEach(System.out::println);
            */
            /*Arrays.stream(arr)
                    .mapToObj(Integer::valueOf)
                    .sorted()
                    .forEach(System.out::println);

             */
        /*Calculate sum and average of numbers*/
        /*int sum = Arrays.stream(arr)
                .sum();
        System.out.println(sum);

        int s = nums.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(s);

        OptionalDouble optsum = Arrays.stream(arr)
                .average();

        optsum.ifPresent(System.out::println);

        OptionalDouble optStreamSum = nums.stream()
                .mapToInt(Integer::intValue)
                .average();
        optStreamSum.ifPresent(System.out::println);

         */

        /*find the max and minimum in  list*/
       /* OptionalInt ans= nums.stream()
                .mapToInt(Integer::intValue)
                .min();
        ans.ifPresent(System.out::println);
        */
        /*OptionalInt ans=Arrays.stream(arr)
                .max();
        ans.ifPresent(System.out::println);
        */
        /*Integer i = nums.stream()
                .max(Comparator.comparing(Integer::intValue)).get();
        System.out.println(i);
        */

        /*Remove the duplicates from list*/
        /*nums.stream()
                .distinct()
                .forEach(System.out::println);
         */

        /*Convert a list to their squares*/
        /*double sum = nums.stream()
                .mapToDouble(num -> Math.pow(num, 2))
                .sum();

        System.out.println(sum);

         */

        /*Second largest and second smallest*/
        /*Optional<Integer> first = nums.stream()
                .sorted(Comparator.comparing(Integer::intValue).reversed())
                .skip(1)
                .findFirst();

        first.ifPresent(System.out::println);

         */

        /*Get the first number greater than 50*/
       /* Optional<Integer> i = nums.stream()
                .filter(s -> s > 50)
                .sorted()
                .findFirst();
        i.ifPresent(System.out::println);

        */

        /*Sum of 2D arrays*/
        /*int sum = arr2d.stream()
                .flatMap(Collection::stream)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);

         */

      /*  Map<Integer, Integer> collect = nums.stream()
                .collect(Collectors.toMap(num->num,val->val*val,(oldValue, newValue) -> oldValue) );

        collect.forEach((key,val)->System.out.println(key+" "+val));

       */

       /* Map<Boolean, List<Integer>> collect = nums.stream()
                .collect(Collectors.partitioningBy(s -> s % 2 == 0));

        collect.forEach((x,y)->System.out.println(x+" "+y=));

        */

        /*Calculate the product of all  numbers  using reduce*/
        Integer reduce = smallList.stream()
                .reduce(1, (x, y) -> x * y);

        System.out.println(reduce);
    }


}
