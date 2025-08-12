public class MergeSort {

    public static void mergeSort(int[] arr, int s, int e){
        int mid = (s+e)/2;
        if(s >= e){
            return;
        }

        mergeSort(arr, s, mid);
        mergeSort(arr, mid+1, e);

        merge(arr, s, mid, e);
    }
    public static void merge(int[] arr, int s, int mid, int e){


        int[] temp = new int[e-s+1];
        int i=s;
        int j=mid + 1;
        int k=0;

        while(i <= mid && j <= e){
            if(arr[i] <= arr[j] ){
                temp[k++] = arr[i++];
            } else{
                temp[k++] = arr[j++];
            }
        }
        
        while(i <= mid ){
            temp[k++] = arr[i++];
        }

        while(j <= e){
            temp[k++] = arr[j++];
        }

        int index = s;
        for(k=0; k<temp.length; k++){
            arr[index + k] = temp[k];
        }

    }


    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
