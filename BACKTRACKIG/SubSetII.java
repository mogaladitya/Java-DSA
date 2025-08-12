import java.util.*; 

public class SubSetII {
    static void helper(int[] nums, List<Integer> temp, int i, List<List<Integer>> ans){
        // this condtion depends on repetation subset or not
       if(ans.contains(temp)){
           return;
        }
        if (i == nums.length) {
           ans.add(new ArrayList<>(temp)); 
           System.out.println(temp);
           return;
       }  

       //include     
       temp.add(nums[i]);
       helper(nums, temp, i + 1, ans);
       
       //Not include condition 
       temp.remove(temp.size() - 1);
       helper(nums, temp, i + 1, ans);


   }
   static List<List<Integer>> subsetsWithDup(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();
    helper(nums, temp, 0, ans);
    return ans;
   }

   public static void main(String[] args) {
    int[] nums = {1,2,2};
    subsetsWithDup(nums);
   }
}