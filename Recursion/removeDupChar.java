public class removeDupChar {
    static void removeChar(boolean[] ar, String str, StringBuilder newStr, int i ){

        if(i == str.length()){
            System.out.println(newStr);
            return;
        }

        char currChar = str.charAt(i);

        if(ar[currChar - 'a'] == true){
            //duplicate found
            removeChar(ar, str, newStr, i + 1);
        } else {
            //No duplicate found
            ar[currChar - 'a'] = true;
            removeChar(ar, str, newStr.append(currChar), i + 1);
        }
    }
    public static void main(String[] args) {
        String str = "aabbccddabedddd";
        removeChar(new boolean[26], str, new StringBuilder(""), 0);
    }
}
