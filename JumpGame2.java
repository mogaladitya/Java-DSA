class JumpGame2 {
    public int jump(int[] nums) {
        int totalJumps = 0;
        int destination = nums.length - 1;

        int cover = 0;
        int lastJump = 0;

        if(nums.length == 1) {
            return 0;
        }

        for(int i=0; i<nums.length; i++){
            cover = Math.max(cover , i + nums[i]);

            if(i == lastJump) {
                lastJump = cover;
                  totalJumps++;
            }

            if(lastJump >= destination){
                return totalJumps;
            }
        }

        return -1;

    }
}