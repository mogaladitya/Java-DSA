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
    int idx = -1;
    

    Node buildTree(int[] nodes){
        idx++; 

        if(nodes[idx] == -1){
            return null;
        }

        Node newNode = new Node(nodes[idx]);

        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);   

        return newNode;
    }

    int heightOFtree(Node root){
        if(root  == null){
            return 0;
        }

        int leftHeight = heightOFtree(root.left);
        int rightHeight = heightOFtree(root.right);

        return Math.max(leftHeight, rightHeight) + 1;

    }
// apporach -> 1 
    int diameter(Node root){
        if(root == null){
            return 0;
        }

        int ldia = diameter(root.left);
        int rdia = diameter(root.right);

        int lh = heightOFtree(root.left);
        int rh = heightOFtree(root.right);

        int selfDia = lh + rh + 1; 

        return Math.max(ldia, Math.max(rdia, selfDia));
    }

    // apporach -> 2

    Info diameter2(Node root){

        if(root == null){
            return new Info(0, 0);
        }

        Info lInfo = diameter2(root.left);
        Info rInfo = diameter2(root.right);

        int dia = Math.max(lInfo.dia, Math.max(rInfo.dia, lInfo.ht + rInfo.ht + 1));
        int ht = Math.max(lInfo.ht, rInfo.ht) + 1; 

        return new Info(dia, ht);
    
        
    }
}


class Info{
    int dia; 
    int ht; 

    Info(int dia, int ht){
        this.dia = dia; 
        this.ht = ht;
    }
}

public class DiameterTree{
    public static void main(String[] args) {
        
        BinaryTree tree = new BinaryTree();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);


        System.out.println(tree.diameter(root));
    }
}