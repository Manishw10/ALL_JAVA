package StreamCodingQue;

import java.util.*;
import java.util.stream.Collectors;

public class UserdefinedObjectQue {
    public static  void main(String[] args) throws Exception {


        List<Employee> emp = Arrays.asList(
                new Employee("Raja", 9000, 1, "Bengaluru", "HR"),
                new Employee("Nandu", 30000, 2, "Chennai", "Testing"),
                new Employee("Helen", 18000, 3, "Bengaluru", "Accounts"),
                new Employee("Rohini", 29000, 4, "Chennai", "Accounts"),
                new Employee("Rakesh", 18000, 5, "Cochin", "HR"),
                new Employee("Harini", 12000, 6, "Cochin", "Accounts"),
                new Employee("Susheela", 22000, 7, "Bengaluru", "Testing"),
                new Employee("Nimisha", 7000, 8, "Chennai", "Accounts")
        );

        /*find all the employee with specific city and the count*/
      /* long bengalurucount =
                emp.stream()
                .filter(e -> e.getCity().equals("Bengaluru"))
                .forEach(System.out::println);
//                .count();

//        System.out.println(bengalurucount);
        */

        /*Print the employee name in uppercase and in sorted order*/
        /*emp.stream()
                .map(s->s.getEmpName().toUpperCase())
                .sorted()
                .forEach(System.out::println);

         */

        /*Get the first employee where dept is HR and if not available  throw exception*/
      /* Employee e= emp.stream()
                .filter(s->s.getDepartment().equals("HRD"))
                .sorted(Comparator.comparing(Employee::getEmpName))
                .findFirst()
                .orElseThrow(()->new EmployeeNotFound("Not found"));

       System.out.println(e);

       */

        /*Get the total salary of all employee with specific deplartment*/
        /*double hrSalary = emp.stream()
                .filter(s -> s.getDepartment().equals("HR"))
                .mapToDouble(Employee::getSalary)
                .sum();
        System.out.println(hrSalary);

         */
       /* Double hr = emp.stream()
                .filter(s -> s.getDepartment().equals("HR"))
                .collect(Collectors.summingDouble(Employee::getSalary));

        System.out.println(hr);
        */

        /*check if all employees have salary greater than particular amount*/

        /*boolean b = emp.stream()
                .allMatch(s -> s.getSalary() > 10000);
        System.out.println(b);
        */

        /*Get the sum of all the salaries and average salary*/
       /* double sum = emp.stream()
                .mapToDouble(Employee::getSalary).sum();

        OptionalDouble average = emp.stream()
                .mapToDouble(Employee::getSalary).average();

        System.out.println(sum+" ");
        average.ifPresent(System.out::println);
        */

        /*Get the map of employee names with their salaries*/
       /* Map<String, Double> collect = emp.stream()
                .collect(Collectors.toMap(Employee::getEmpName, Employee::getSalary));

        System.out.println(collect);
        */

        /*print the employee details from highest to lowest salary*/
        /*emp.stream()
                .sorted((e1,e2)->Double.valueOf(e2.getSalary()).compareTo(Double.valueOf(e1.getSalary())))
                .forEach(System.out::println);

         */
       /* emp.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(System.out::println);

        */


        /*Get the employees with the highest salary*/
        /*
        //------This will only print only 1 emp---
        Optional<Employee> max = emp.stream()
                .max(Comparator.comparing(Employee::getSalary));
        System.out.println(max);
        */
        //--------If multiple employees present
        /*double asDouble = emp.stream()
                .mapToDouble(s -> s.getSalary())
                .max()
                .getAsDouble();

        emp.stream()
                .filter(s->s.getSalary()==asDouble)
                .forEach(System.out::println);

         */

        /*Get the employee with second highest salary*/
       /* Optional<Employee> first = emp.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst();

        first.ifPresent(System.out::println);
        */

        /*Employee who salary is greater than average salary*/
       /* Double averageSalary = emp.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(averageSalary);

        emp.stream()
                .filter(s->s.getSalary()>averageSalary)
                .forEach(System.out::println);

        */
        /*Get the employee with longest name*/
        /*emp.stream()
                .max(Comparator.comparing(Employee::getEmpName))
                .ifPresent(System.out::println);

         */

        /*List all employee by departments*/
        /*Map<String, List<Employee>> collect = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        collect.forEach((key,val)->{
                System.out.print(key+" ");
                 val.forEach((x)->{
                    System.out.println(x.getEmpName());
                });
            });

         */

        /*Count the employees by department*/
    /*    Map<String, Long> collect = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        collect.forEach((key,val)-> System.out.println(key+" "+val));

     */
        /*Get the sum of salaries of all the employee by department*/
        /*emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)))
                .forEach((k,v)-> System.out.println(k+" "+v));

         */
        /*Check if employees belong to particular department*/
        /*boolean hr = emp.stream()
                .anyMatch(s -> s.getDepartment().equals("HR"));
        System.out.println(hr);

         */

        /*List the employees grouping by cities but belongs to same department*/
       /* emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.groupingBy(Employee::getCity)))
                .forEach((key,v)-> System.out.println(key+" "+v));

        */
        /*Find the department with the highest average salary*/
        Map<String, Double> collect = emp.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

        String s = collect.keySet().stream()
                .max(Comparator.comparing((d) -> collect.get(d)))
                .get();

        System.out.println(s+ " "+ collect.get(s));

/*Find the second-highest distinct number from a List using Java 8 Streams.*/
        List<Integer> chatgpt = Arrays.asList(
                10, 20, 5, 30, 20, 40, 30
        );
        java.util.Optional<Integer> jj =chatgpt.stream()
                .distinct()
                .sorted((a, b) -> b.compareTo(a))
                .skip(1)
                .findFirst();

        jj.ifPresent(System.out::print);

        System.out.println("--------------------");


        String str = "programming";

        Map<Character,Long> and= str.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.groupingBy(
                        c->c,
                        Collectors.counting()
                ));

        System.out.println(and);


    }

}
