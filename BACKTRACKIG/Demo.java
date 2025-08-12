import java.util.HashSet;
import java.util.Set;

public class Demo{

    
    public static void backtrack(char[] arr,StringBuilder sb , Set<String> set, int length)
    {   

        if(sb.length() == length){
            set.add(sb.toString());
            return; 
        }

        for(int i=0; i<arr.length; i++)
        {  
            char ch = arr[i];
            sb.append(ch);

            backtrack(arr, sb, set, length);

            sb.deleteCharAt(sb.length() -1);
        }

    }


    public static String findDifferentBinaryString(String[] nums) {
        char[] arr = {'1', '0'}; 
        Set<String> set = new HashSet<>();
        backtrack(arr,new StringBuilder(), set, nums[0].length());

        for(String num : nums)
        {

            if(!set.contains(num)){
                return num;
            }
        }

        return "";
    }
    public static void main(String[] args) {
        
        String[] nums =  {"01","10"};
        char[] arr = {'1', '0'}; 
        Set<String> set = new HashSet<>();
        backtrack(arr,new StringBuilder(), set, nums[0].length());

        System.out.println(set);

    }
}
