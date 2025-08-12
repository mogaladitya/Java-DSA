public class SmallerANDequal {
    static int count(int[] ar, int k){
        int l=0;
        int r=ar.length -1;
        int m=0;
        
        while(l <= r){
            m = (l + r)/ 2;
            if(k == ar[m]){
                while(m + 1 < ar.length && ar[m+1] == k ){
                    m++;
                }
                break;
            }
            else if(k < ar[m]){
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        //case when element is not exit means k 
        if(ar[m] > k){
            return m;
        } 
        // if k is exist then directly return mid + 1
        else {
            return m + 1;
        }
    }
    public static void main(String[] args) {
        
        int[] ar = {2, 6, 12, 18, 21, 24, 26, 26};
       int ans = count(ar, 25);
       System.out.println(ans);
    }
}
