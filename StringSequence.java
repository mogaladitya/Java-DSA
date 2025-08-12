import java.util.*;

class StringSequence {
    static List<String> stringSequence(String target) {
        List<String> ans = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        
        for (int i = 0; i < target.length(); i++) {
          
            while (current.length() <= i || current.charAt(i) != target.charAt(i)) {

                if (current.length() <= i) {
                    current.append('a');
                } else {
                    current.setCharAt(i, (char) (current.charAt(i) + 1));
                }
                ans.add(current.toString());
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String target = "abc";
        List<String> result = stringSequence(target);
        System.out.println(result); // Output: ["a","aa","ab","aba","abb","abc"]

        target = "he";
        result = stringSequence(target);
        System.out.println(result); // Output: ["a","b","c","d","e","f","g","h","ha","hb","hc","hd","he"]
    }
}
