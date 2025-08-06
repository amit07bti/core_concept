package java_8_interfaces;
@FunctionalInterface


public interface DemoFunctionalInterface {
     void m1();
     default void  m4(){
         System.out.println("this is default method");
     }
     default  void m5(){
         System.out.println("m5");
     }
     static void m2(){
         System.out.println("static");
     }

}
