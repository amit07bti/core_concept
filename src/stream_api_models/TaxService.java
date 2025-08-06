package stream_api_models;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TaxService {
    public  static  List<Employee>  evaluateTaxUser(){
     return    DataBase.getEmployees().stream().filter(emp  -> emp.getSalary()>90000).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        System.out.println(evaluateTaxUser());


//        List<Integer> numbers = Arrays.asList(10, 5, 20, 15, 30, 25);
//
//        Integer secondHighest = numbers.stream()
//                .sorted((a, b) -> b - a)  // Sort in descending order
//                .skip(1)                  // Skip the first (highest) number
//                .findFirst()               // Get the next (second-highest) number
//                .orElse(-1);               // Default if list is too small
//
//        System.out.println("Second highest: " + secondHighest);
//
//List<Integer> numbers= Arrays.asList(2);
//        int secodHighest=   numbers.stream().sorted((a,b)->b-a).skip(1).findFirst().orElse(-1);
//
//        System.out.println(secodHighest);

//
//        List<Integer> num =Arrays.asList(2,45,7,8,9);
//        int sec3= num.stream().sorted((a,b)->a-b)     //  2,7,8,9,45
//                .skip(3)                            // 9,45
//                .findFirst()                         // pick the first number of remaining sream()
//                .orElse(-1);
//        System.out.println(sec3);


//        List<Integer> num =Arrays.asList(2,45,7,8,9);
//
//        List<Integer> sec3=num.stream().sorted().collect(Collectors.toList());
//        System.out.println(sec3);
        List<Integer> num =Arrays.asList(1,    6,   4,    7,  47);

        int second=     num.stream().sorted((x,y) -> y-x).skip(1).findFirst().orElse(-1);
        System.out.println(second);

    }

}
