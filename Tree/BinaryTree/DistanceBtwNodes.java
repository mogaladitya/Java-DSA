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
    Node lca(Node root, int n1, int n2){

        if(root == null || root.data == n1 || root.data == n2){
            return root;
        }

        Node left = lca(root.left, n1, n2);
        Node right = lca(root.right, n1, n2);

        if(right == null){
            return left;
        }

        if(left == null){
            return right;
        }

        return root;

    }

    int lcaDist(Node root, int n){
        if(root == null){
            return -1; 
        }

        if(root.data == n){
            System.out.println( " root data is " + root.data  + "| " );
            return 0; 
        }

        System.out.println("before return "  + root.data + "  " );
        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);
        System.out.println("after return " + root.data + "  " );

        if(leftDist == -1 && rightDist == -1){
            System.out.print(-1 + " ");
            return -1;
        } else if(leftDist == -1){
           System.out.println( "right dist is " + root.data + "  " + rightDist + " | ");
            return rightDist + 1;
        } else {
            System.out.println( " left dist is " + root.data + "  " +  leftDist + " | ");
            return leftDist + 1;
        }
    }

    int minDist(Node root, int n1, int n2){
        Node lc = lca(root, n1, n2);

        int dist1 = lcaDist(lc, n1);
        int dist2 = lcaDist(lc, n2);


        return dist1 + dist2;

    }
}

public class DistanceBtwNodes {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(8);
     
       System.out.println(tree.minDist(root, 4, 7));
    }
}
