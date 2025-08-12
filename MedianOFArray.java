public class MedianOFArray {
    static float medianOFarr(int[] ar1, int[] ar2){

        int i=0;
        int j=0;
        int k=0;

       int[] a =new int[ar1.length + ar2.length];

        while(i < ar1.length && j<ar2.length && k <= a.length/2){

            if(ar1[i] < ar2[j]){
                a[k] = ar1[i];
                i++;
                k++;
            }
            else {
                a[k] = ar2[j];
                j++;
                k++;
            }
        }

        while(i < ar1.length && k <= a.length/2){
                a[k] = ar1[i];
                i++;
                k++;
        }

        while(j < ar2.length && k <= a.length/2){
            a[k] = ar2[j];
            j++;
            k++;
         }


         if(a.length%2 == 0){
            int mid = a.length/2;

            return a[mid] + a[mid-1];
         }
         else {
            int mid = a.length/2;

            return a[mid];
         }
    }

    public static void main(String[] args) {
        

        int[] ar1 = {2,3,5,7};

        int[] ar2 = {4,6,9,10,17};

        System.out.println(medianOFarr(ar1, ar2));
    }
}
