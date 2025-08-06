package lambda_expression;

//todo lambda syntax    () ->{ body }


interface Calculator{

   // void switchOn();
//    void sum(int input);
    int substract(int a, int b);
}

public class CalculatorImpl {



    public static void main(String[] args) {

       /* Calculator calculator= ()  -> System.out.println("SwitchOn");
        calculator.switchOn();  */
//       Calculator calculator= (input)  -> System.out.println("sum :"+input);
//       calculator.sum(133);
       Calculator calculator= ( a, b) ->  a-b;
        System.out.println(calculator.substract(12,24));


    }
}
