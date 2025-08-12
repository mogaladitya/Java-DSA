public class Main {
    static void fun(int n){

        if(n < 1){
            return;
        }

        System.out.println(n);
        fun(n-1);
        System.out.println("aditya");
    }

    static int fibo(int n){
        if(n == 1 || n==2){
            return 1;
        }
        return fibo(n - 2) + fibo(n - 1);
    }

    static void PrintN(int n ){
        int sum = 0;

        if( n == 0){
            return;
        }
       
        PrintN(n - 1);
        System.out.println(n);
      
    }

    static int countDigit(int n)
    {
        if(n == 1)
        {
            return 1;
        }
        return countDigit(n/10) + 1;
    }

    static int sumNnums(int n){
        if(n == 1){
            return 1;
        }
        return sumNnums(n-1) + n;
    }

    

    static int sumDigit(int n)

    {
        if(n == 0){
            return 0;
        }
        int digit = n%10;
        return sumDigit(n/10) + digit;
    }

    public static void main(String[] args) {
        
        System.out.println(sumDigit(512));
    }
    
}
