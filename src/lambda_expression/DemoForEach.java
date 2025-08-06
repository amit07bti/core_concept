package lambda_expression;

import java.util.ArrayList;
import java.util.List;

public class DemoForEach {
    public static void main(String[] args) {

        List<String> list= new ArrayList<>();
        list.add("mohan");
        list.add("raj");
        list.add("sohan");
        list.add("karan");
        list.add("raju");
        for (String var: list){
            System.out.println("print   "+var);
        }
        list.stream().forEach(t -> System.out.println(t));

    }
}
