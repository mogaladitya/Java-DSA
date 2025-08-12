public class RemoveAdjcentDup {
    static String removeUtil(String s){

        if(s.length() == 1){
            return s;
        }

        StringBuilder sb = new StringBuilder();

        int i=0;

        while(i < s.length()){

            int i = j;

            if(j < s.length()-1 && s.charAt(j)  == s.charAt(j+1)){
                j++;
            }

            if(i == j){
                sb.append(s.charAt(i));
            }

            i = j+1;
        }

        String ans = sb.toString();

        if(ans.equals(s)){
            return ans;
        }

        return removeUtil(ans);    

    }
    public static void main(String[] args) {
        
    }
}
