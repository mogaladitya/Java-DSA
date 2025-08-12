public class RopeQuestion {
    

    static int ropeLength(int n, int a, int b, int c){
        
        if(n == 0){
            return 0;
        } else if(n < 0){
            return -1;
        }


        int temp1 = ropeLength(n-a, a, b, c);
         int temp2 = ropeLength(n-b, a, b, c);
         int temp3 = ropeLength(n-c, a, b, c);


         int pieces = Math.max(temp3, Math.max(temp1, temp2));

         if(pieces == -1){
            return -1;
         }

         return pieces + 1;
    }


    public static void main(String[] args) {
        System.out.println(ropeLength(15, 5, 8, 7));
    }
}
