public class PivotIdx {
    static void pivotIndex(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];

        pre[0] = nums[0];
        for(int i=1; i<n; i++){
            pre[i] = nums[i] + pre[i-1];
        }


        suf[n-1] = nums[n-1];
        for(int i=n-2; i>=0; i--){
            suf[i] = nums[i] + suf[i+1];
        }
       
        for(int i=0; i<n; i++){
            System.out.print(pre[i] + " ");
        }
        System.out.println();
        for(int i=0; i<n; i++){
            System.out.print(suf[i] + " ");
        }
    }
    public static void main(String[] args) {
        int[] nums = {0,2,1,-6,6,-7,9,1,2,0,1};

        pivotIndex(nums);
    }
}
