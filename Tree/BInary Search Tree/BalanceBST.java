import java.util.ArrayList;

class Node{
    int data; 
    Node left; 
    Node right;

    Node(int data){
        this.data = data;
    }
}


class BST {

    public void getInorder(ArrayList<Integer> ar, Node root){

        if(root == null){
            return;
        }

        getInorder(ar, root.left);
        ar.add(root.data);
        getInorder(ar, root.right);

    }

    public Node createBST(ArrayList<Integer> ar, int st, int end){

        if(st > end){
            return null;
        }

        int mid = (st + end)/2;

        Node root = new Node(ar.get(mid));

        root.left = createBST(ar,st ,mid -1 );
        root.right = createBST(ar, mid+1, end);

        return root;

    }

    public Node balanceBST( Node root ){

        ArrayList<Integer> ar = new ArrayList<>();
        getInorder(ar, root);

        createBST(ar, 0, ar.size() -1);

        return root;
    }


}


public class BalanceBST {
    
}
