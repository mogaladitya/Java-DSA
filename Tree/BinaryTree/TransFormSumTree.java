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

    void preOrder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + "  ");
        preOrder(root.left);
        preOrder(root.right);
    }

    int transform(Node root){

        if(root == null){
            // System.out.println(0);
            return 0;
        }

        
        int leftChild = transform(root.left);
        // System.out.println("leftchild" + leftChild);
        int rightChild = transform(root.right);
        // System.out.println("rightchild" + rightChild);

        int data = root.data; 
        // System.out.println("root data" + data);
        
        int newLeft = root.left == null ? 0 : root.left.data; 
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + newRight + leftChild + rightChild;
        
        return data; 
    }

}

public class TransFormSumTree {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(8);
        
        tree.preOrder(root);

        System.out.println();
        tree.transform(root);

        tree.preOrder(root);

    }
}
