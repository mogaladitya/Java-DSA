class GcdArray {
    static long gcd(long a, long b) {
       int min=0;
       if(a > b){
        min =(int) b;
       } else {
        min = (int)a;
       }

       for(int i=min; i>=1; i--){
        if(a%i == 0 && b%i == 0){
            return(int) i;
        }
       }
       return 1;
    }

    static long lcm(long a, long b) {
        return Math.abs(a*b) / gcd(a, b);
    }

    static long gcdOfArray(int[] arr){
        long res = arr[0];
        for(int i=1; i < arr.length; i++){
            res = gcd(res, arr[i]);
        }
        return res;
    }

    static long lcmOfArray(int[] arr){
        long res = arr[0];
        for(int i=1; i < arr.length; i++){
            res = lcm(res, arr[i]);
        }
        return res;
    }

    static int[] subArray(int[] arr, int index, int n){
        int[] res = new int[n - 1];
        for(int i = 0, j = 0; i < n; i++){
            if(i == index) {
                continue;
            }
            res[j++] = arr[i];
        }
        return res;
    }

    static long maxScore(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return (long) nums[0] * nums[0];
        }

       long maxScore = lcmOfArray(nums) * gcdOfArray(nums);
        for (int i = 0; i < n; i++) {

            int[] sub = subArray(nums, i, n);

            long currentScore = lcmOfArray(sub) * gcdOfArray(sub);
            
            maxScore = Math.max(maxScore, currentScore);
        }

        return maxScore;
    }

     public static void main(String[] args) {
        int[] nums = {2 ,4, 8 , 16};
        long ans = maxScore(nums);
        System.out.println(ans);

     }
}
