import java.util.*;

public class Demo {
    public static void main(String[] args) {
        
        HashMap<String, Integer> map = new HashMap<>();

        map.put("bapu", 10) ; 
        map.put("aditya", 11) ; 
        map.put("nikhil", 12) ; 
        map.put("prafull", 13) ; 
        map.put("krushna", 14) ; 
        


        // Set<String> set = map.keySet();

        // System.out.println(set);


        for(String s : map.keySet()) {
            System.out.println(map.get(s));
        }

        
    }
}