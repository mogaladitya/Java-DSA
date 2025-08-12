class Node{
    int data; 
    Node left; 
    Node right;

    Node(int data){
        this.data = data; 
        this.left = null;
        this.right = null;
    }
}

class BinaryTree{
    
    int kthAncestor(Node root, int n, int k){

        if(root == null){
            return -1; 
        }

        if(root.data == n){
            return 0;
        }


        int leftS = kthAncestor(root.left, n, k);
        int rightS = kthAncestor(root.right, n, k);

        if(leftS == -1 && rightS == -1){
            return -1;
        } 

        int max = Math.max(leftS, rightS);
        if(max + 1 == k){
            System.out.println(root.data);
        }
        return max + 1;
    }
}

public class KthAncestor {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(8);

        tree.kthAncestor(root, 7, 1);
    }
}



