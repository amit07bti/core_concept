package lambda_expression;


import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SupplierDemo {



    public static void main(String[] args) {
       Supplier<String> supplier=   () ->  "Hi java edusol";

        System.out.println(supplier.get());





    }
}
