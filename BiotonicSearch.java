public class BiotonicSearch {
    static int accesendingBinarySearch(int a[], int key, int range){

        int l=0; 
        int r=range;
        int m =0;

        while(l <= r){

            m = (l + r)/2;

            if(a[m] == key){
                return m;
            }
            else if(a[m] > key){
                r = m - 1;
            } else {
                l = m + 1;
            }
        }

        return -1;
    }


    static int descendingBinarySearch(int a[], int key, int range){

        int l=range; 
        int r=a.length - 1;
        int m =0;

        while(l <= r){

            m = (l + r)/2;

            if(a[m] == key){
                return m;
            }
            else if(a[m] > key){
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        return -1;
    }

    static int bitonicPoint(int a[]){
        int l= 0;
        int r= a.length - 1 ;
        int m=0;

        while(l <= r){
            m = (l + r)/2;

            if(a[m] > a[m-1] && a[m] > a[m+1] ){
                return m;
            } 
            else if(a[m] > a[m-1] && a[m] < a[m+1]){
                l = m;
            } else {
                r = m;
            }
        }

        return -1;
        
    }

    static int searchBitonicElement(int a[], int key, int bIndex) {
        
        if(key == a[bIndex]){
            return bIndex;
        }
        if(key > a[bIndex]){
            return -1;
        }

        int res1 = accesendingBinarySearch(a, key,bIndex - 1);
        if(res1 != -1){
            return res1;
        } 

        int res2 = descendingBinarySearch(a, key,bIndex + 1);
        if(res2 != -1){
            return res2;
        }

        return -1;
    }
    public static void main(String[] args) {
    
        int a[] = {1, 4, 6, 8, 10, 9, 7, 5 };

        int bIndex = bitonicPoint(a);
        int key = 9;

        System.out.println(searchBitonicElement(a, key, bIndex));
    }    
}
