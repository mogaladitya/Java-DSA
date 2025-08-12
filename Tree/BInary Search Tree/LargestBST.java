import java.util.ArrayList;

class Node{
    int data; 
    Node left;
    Node right; 

    Node(int data){
        this.data = data; 
        this.right = null;
        this.left = null;
    }
}

class Info{
    boolean isBST;
    int size;
    int min;
    int max; 

    Info(boolean isBST, int size, int min, int max){
        this.isBST = isBST;
        this.size = size;
        this.min = min; 
        this.max = max;
    }
}

class BST {
    int maxBST = 0;

    public Info largestBST(Node root){

        if(root == null){
            return new Info(true, 0,Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);

        int size = leftInfo.size + rightInfo.size + 1; 
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

    
        if(root.data <= leftInfo.max || root.data >= rightInfo.min){
            return new Info(false, size, min, max);
        }

        if(leftInfo.isBST && rightInfo.isBST){
            maxBST = Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }


        return new Info(false, size, min, max);

    }

    public void getInorder(ArrayList<Integer> ar, Node root){

        if(root == null){
            return;
        }

        getInorder(ar, root.left);
        ar.add(root.data);
        getInorder(ar, root.right);

    }

    public Node createBalanceBST(ArrayList<Integer> arr, int st, int end){

            if(st > end){
                return null;
            }

            int mid = (st + end)/2;
            Node root = new Node(mid);

            root.left = createBalanceBST(arr, st, mid-1);
            root.right = createBalanceBST(arr, mid+1, end);

            return root;
    }


    public Node mergeBST(Node root1, Node root2){

        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(arr1,root1);

        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(arr2 , root2);

        int i=0, j=0;
        ArrayList<Integer> merge = new ArrayList<>();
        while(i<arr1.size() && j<arr2.size()){

            if(arr1.get(i) <= arr2.get(j)){
                merge.add(arr1.get(i));
                i++;
            } else {
                merge.add(arr2.get(j));
                j++;
            }
        }

        while(i < arr1.size()){
            merge.add(arr1.get(i));
            i++;
        }

        while(j < arr2.size()){
            merge.add(arr2.get(j));
                j++;
        }
        
        return createBalanceBST(merge, 0, merge.size() -1);



    }

}

public class LargestBST {
    public static void main(String[] args) {
        
    }
}
