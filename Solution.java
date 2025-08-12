public class Solution{
    public static int coinchange(int arr[] , int val , int i){
        if(val == 0){
            return 1;
        }

        if(i >=arr.length || val < 0){
            return 0;
        }

        int include = coinchange(arr, val - arr[i], i);
        int excluded = coinchange(arr, val, i+1);

        return include + excluded;
    }
    public static void main(String[] args) {
        int arr[] = {1 , 2 , 3};
        int val = 4;
        int i =0;

     int ans =   coinchange(arr, val, i);

     System.out.println(ans);

    }
}