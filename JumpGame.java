public class JumpGame {
    
        public boolean canJump(int[] nums) {
        int finalPostion = nums.length - 1;
    
        for (int i=nums.length-2; i>=0; i-- ){
            if((nums[i] + i) >= finalPostion) {
                finalPostion = i;
            }
        }
    
        return finalPostion == 0;
        }
    
}
