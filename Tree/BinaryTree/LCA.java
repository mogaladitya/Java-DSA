import java.util.ArrayList;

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
    
    boolean getPath(Node root, int n, ArrayList<Node> path){
        if(root == null){
            return false;
        }

        path.add(root);

        if(root.data == n){
            return true;
        }

        boolean leftFound = getPath(root.left, n, path);
        boolean rightFound = getPath(root.right, n, path);

        if(leftFound || rightFound){
            return true; 
        }


        path.remove(path.size() - 1);

        return  false; 

    }

    Node lca(Node root, int n1, int n2){
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root,n1, path1);
        getPath(root,n2, path2);

        int i=0;
        for(; i<path1.size() && i<path2.size(); i++){

            if(path1.get(i) != path2.get(i)){
                break; 
            }
        }

        return path1.get(i-1);
    }


    Node lca2(Node root, int n1, int n2){

        if(root == null || root.data == n1 || root.data == n2){
            return root;
        }

        Node left = lca2(root.left, n1, n2);
        Node right = lca2(root.right, n1, n2);

        if(right == null){
            return left;
        }

        if(left == null){
            return right;
        }

        return root;

    }
}

public class LCA {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(7);
        root.right.right = new Node(8);
        
        System.out.println(tree.lca(root, 4, 5).datax);
    }
}
