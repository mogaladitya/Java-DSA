import java.util.*;

public class TillingProblem {

    static int tillingWays(int n){
        if(n == 0 || n == 1){
            return 1;
        }

        int vertically = tillingWays(n - 1);
        int horizentally = tillingWays(n - 2);

        return vertically + horizentally;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(tillingWays(n));
    }
}
