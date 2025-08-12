public class Permution {

    static void swap(char[] ar, int i, int fi){
        char temp = ar[i];
        ar[i] = ar[fi];
        ar[fi] = temp;
    }

    static void permution(char[] ar, int fi){
        //base condition
        if(fi == ar.length){
            System.out.println(ar);
            return;
        }

        for(int i=fi; i<ar.length; i++){
            swap(ar, i, fi);
            permution(ar, fi + 1);
            swap(ar, i, fi);
        }
    }
    public static void main(String[] args) {
        String s = "abc";
        permution(s.toCharArray(), 0);
    }
}
