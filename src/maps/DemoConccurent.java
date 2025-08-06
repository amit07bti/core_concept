package maps;

import java.util.concurrent.ConcurrentHashMap;

public class DemoConccurent {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer,String>  obj = new ConcurrentHashMap();
        obj.put(1,"java");
        obj.put(2,"SpringBoot");
        System.out.println(obj.get(1));
    }
}
