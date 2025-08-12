import java.util.LinkedList;
import java.util.Queue;

/*
    1. Create a Node class with data, left, and right pointers.

    2. Read the preorder sequence, which includes markers for nulls.

    3. Use a recursive approach to build the tree:

    a. The first element is the root.

    b. Then recursively build the left subtree.

    c. Then recursively build the right subtree.
 */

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
    
//Build tree function 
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

//print preorder sequence function
    void preOrder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + "  ");
        preOrder(root.left);
        preOrder(root.right);
    }

//print inorder sequence function
    void inOrder(Node root){
        if(root == null){
            return;
        }

        inOrder(root.left);
        System.out.print(root.data + "  ");
        inOrder(root.right);
    }

//print posorder sequence function
    void postOrder(Node root){
        if(root == null){
            return;
        }

        postOrder(root.left);   
        postOrder(root.right);
        System.out.print(root.data + "  ");
    }

//print level Order travarsal
    void levelOrder(Node root){
        if(root == null){
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){

            Node currNode = q.remove();

            if(currNode == null){
                System.out.println();

                if(q.isEmpty()){
                    break; 
                } else {
                    q.add(null);
                }

            } else{

                System.out.print(currNode.data + " ");

                if(currNode.left != null){
                    q.add(currNode.left);
                }

                if(currNode.right != null){
                    q.add(currNode.right);
                }

            }

        }

    }

//print the height of tree
    int heightOFtree(Node root){
        if(root  == null){
            return 0;
        }

        int leftHeight = heightOFtree(root.left);
        int rightHeight = heightOFtree(root.right);

        return Math.max(leftHeight, rightHeight) + 1;

    }

//count complete node of tree
    int countNodes(Node root){
        if(root == null){
            return 0;
        }

        int lcount = countNodes(root.left);
        int rcount = countNodes(root.right);

        return lcount + rcount + 1;
    }

//count sum of all nodes
    int sumNodes(Node root){
        if(root == null){
            return 0; 
        }

        int leftsum = sumNodes(root.left);
        int rightsum = sumNodes(root.right);

        return leftsum + rightsum + root.data;
    }

}   
  
public class Solution{
    public static void main(String[] args) {
    
        int[] nodes = {1,2,4,-1,-1, 5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree(); 
        Node root = tree.buildTree(nodes);

        tree.levelOrder(root);

    }
}