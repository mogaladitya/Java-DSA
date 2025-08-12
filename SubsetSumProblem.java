public class SubsetSumProblem {
    

    static int subsetSum(int[] ar, int sum, int i){

        if(sum == 0){
            return 1;
        }
        if(sum < 0){
            return 0;
        }
        if(i == ar.length){
            return 0;
        }
        //picked
        int left = subsetSum(ar, sum - ar[i], i + 1);


        //not picked
        int right = subsetSum(ar, sum , i + 1);


        return left + right;
    }

    public static void main(String[] args) {
        int[] ar = {10, 20, 15, 5};
        System.out.println(subsetSum(ar, 25, 0));
    }
}
