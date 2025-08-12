import javax.crypto.Mac;

public class WoodCutting {
    static int findWoodCount(int[] ht, int m){

        int wc = 0;

        for(int i=0; i<ht.length; i++){
            if(ht[i] > m){
                wc = wc + (ht[i] - m);
            }
        }
        return wc;
    }
    static int MachineHeight(int[] ht, int b){
        int max = ht[0];
        for(int i=1; i<ht.length; i++){
            if(max < ht[i]){
                max = ht[i];
            }
        }

        int l=0, h=max, mid=0;

        while(l<=h){
            mid = (l+h)/2;

            int wc = findWoodCount(ht,mid);

            if(wc == b || l == mid){
                return mid;
            }
            else if(wc > b){
                l=mid;
            } 
            else{
                h=mid;
            }
        }
        
        return -1;
    }

    public static void main(String[] args) {
        int[] ht = {20,15,10,17};
        int b = 8;

       System.out.println(MachineHeight(ht, b));
    }
}
