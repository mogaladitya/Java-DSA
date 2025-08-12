public class HeapSort {
    public static void heapfify(int arr[], int i, int size){

        int left = 2*i + 2;
        int right = 2*i + 1;
        int maxIdx = i;

        if(left < size && arr[left] > arr[maxIdx]){
            maxIdx = left;
        }

        if(right < size && arr[right] > arr[maxIdx]){
            maxIdx = right;
        }

        if(maxIdx != i){

            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx]= temp;

            heapfify(arr, maxIdx, size);
        }
    }

    public static void heapSort(int arr[]){

        int n = arr.length;

        for(int i=n/2; i>=0; i--){
            heapfify(arr,i, n);
        }
        
        for(int i=n-1; i>= 0; i--){

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapfify(arr, 0, i);
        }
    }
    public static void main(String[] args) {
        
        int[] arr = {4 ,3 ,6};
        heapSort(arr);

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }

    }
}
