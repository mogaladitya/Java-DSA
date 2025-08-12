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

class BST {
    public Node insert(Node root, int val){

        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    public void inOrder(Node root){
        
        if(root == null){
            return;
        }

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public boolean search(Node root, int key){

        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        // boolean check = root.data > key ?  search(root.left, key) :  search(root.right, key);

        // return check ;


        if(root.data > key){
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }

    }

    public Node delete(Node root, int val){
        
        if(root.data < val){
            root.right = delete(root.right, val);
        } else if(root.data > val){
            root.left = delete(root.left, val);
        } else {

            //case 1 child node
            if(root.left == null && root.right == null){
                return null;
            }
            
            //case 2 for only one childe
            if(root.left == null){
                return root.right;
            } else if(root.right == null){
                return root.left;
            }

            // case 3 two child 

            Node is = findInorderSuccessor(root.right);
            root.data = is.data;
            root.right = delete(root.right, is.data);
        }

        return root;

    }

    public Node findInorderSuccessor(Node root){
        while(root.left != null){
            root = root.left; 
        }

        return root;
    }

    public void printInRange(Node root, int k1, int k2){
        if(root ==null){
            return;
        }

        if(root.data >= k1 && root.data <= k2){

            printInRange(root.left, k1, k2);
            System.out.println(root.data + "  ");
            printInRange(root.right, k1, k2);

        } 
        else if(root.data < k1){

            printInRange(root.left, k1, k2);

        } 
        else {
            printInRange(root.right, k1, k2);
        }
    }

    public void printRootToPath(Node root, ArrayList<Integer> path){
        
        if(root == null){
            return;
        }
        path.add(root.data);

        if (root.left == null && root.right == null){
            System.out.println(path);
        }

        printRootToPath(root.left, path);
        printRootToPath(root.right, path);

        path.remove(path.size() - 1);
    }

    public boolean isValidBST(Node root, Node min, Node max){

            if(root == null){
                return true;
            }

            if(min != null && root.data <= min.data){
                return false;
            } else if(max != null && root.data >= max.data)  {
                return false;
            }


            return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);

        }
    
    public Node mirror(Node root){

        if(root == null){
            return null;
        }

        Node leftMirror = mirror(root.left);
        Node righMirror = mirror(root.right);

        root.left = righMirror;
        root.right = leftMirror;

        return root; 
    }

}

public class BuildBST {
    public static void main(String[] args) {

        BST tree = new BST();
        Node root = null; 
        
        int[] values = {5, 1 , 3 , 4 , 7};

        for(int i=0; i<values.length; i++){
            root = tree.insert(root, values[i]);
        }

        
        tree.printRootToPath(root, new ArrayList<>());
    }
}