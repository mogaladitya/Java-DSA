public class Minimum_swaps_and_K_together {

    static int minSwap(int[] arr, int k) {

        
        int window = 0; 
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] <= k){
                window++;
            }
        }
        
    
        int count = 0;
        // count the total 1st window
        for(int i=0; i<window; i++){
            if(arr[i] > k){
                count++;
            }
        }
        
        int minSwap = count;
    
    
        for(int i=1; i<arr.length - window + 1; i++){
            //remove last element 
            if(arr[i-1] > k){
                count--;
            }
            //add next element
            if(arr[i + window - 1] > k ){
                count++; 
            }
            
            minSwap = Math.min(count, minSwap);
            
        }
        
        return minSwap; 
    }

    public static void main(String[] args) {
        int arr[] = {1 ,2}
    }
}
