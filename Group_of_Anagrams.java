import java.util.*;

public class Group_of_Anagrams{
    public List<List<String>> groupAnagrams(String[] strs){
        HashMap<String , List<String>> map = new HashMap<>();

        for(String s : strs) {
            char ch []= s.toCharArray();
            Arrays.sort(ch);
            String sorted = String.valueOf(ch);

            if(!map.containsKey(sorted)) {
                map.put(sorted , new ArrayList<>());

            }
            map.get(sorted).add(s);
        }
        return new ArrayList(map.values());


      
    }
}

