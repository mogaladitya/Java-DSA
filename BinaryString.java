public class BinaryString {

    static void binaryString(int n, int lastPlace, String result){
        
        if(n == 0){
            System.out.println(result);
            return;
        }

        binaryString(n-1, 0, result+"0");

        if(lastPlace == 0){
            binaryString(n-1, 1, result+"1");
        }

  
    }
    public static void main(String[] args) {
        binaryString(3, 0, "");
    }
}
