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

    void kthLevelNodes(Node root, int level, int k){

        if(root == null){
            return;
        }

        if(k == level){
            System.out.print(root.data + " ");
            return;
        }

        kthLevelNodes(root.left, level+1, k);
        kthLevelNodes(root.right, level+1, k);
    }

}

public class KthLevel {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(8);
     
        tree.kthLevelNodes(root, 1 , 3);
    }
}
