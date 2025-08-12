class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList{
    Node head;
    void printLinkedList(){
        Node curr = head;

        while(curr != null){ // change the condition for curr.next to upto we want
            System.out.print(curr.data + "->");
            curr = curr.next;
        }
        System.out.print("null");
    }

    void add(int data){

        Node temp = new Node(data); 

        if(head == null){
            head = temp;
        } else {

            Node curr = head;
            while(curr.next != null){   
                curr = curr.next;
            }
            curr.next = temp;
        }
    }

    void addfirst(int data){

        Node temp = new Node(data);
        if(head == null){
            head = temp;
        } else{
            temp.next = head;
            head = temp;

        }

    }

    void addindex(int index, int data){
       if(index == 0){
        addfirst(data);
       }
        else{
        Node temp = new Node(data);

        int count = 0;
        Node curr = this.head;


        while(count < index-1){
            curr = curr.next;
            count++;
        }

        temp.next = curr.next;
        curr.next = temp;

       }
    }

    void removeLast(){

        if(head == null){

        } else if( head.next == null){

            head = null;
        } else if(head.next != null){

            Node curr = head;
            while(curr.next.next != null){
                curr = curr.next;
            }
            curr.next = null;
        }

    }

    void removeFirst(){

        if(head == null){

        } else if( head.next == null){

            head = null;
        } else if(head.next != null){

            Node curr = head;

            head = head.next;
            curr.next = null;
        }

    }


    int indeOf(int element){

        Node curr = head;
        int count = 0;

        while(curr != null){
            
            if(curr.data == element){
                return count;
            }
            curr = curr.next;
            count++;

        }


        return -1;


    }
}

public class Intro{

public static void main(String[] args) {

    LinkedList l1 = new LinkedList();
    l1.add(1);
    l1.add(2);
    l1.addfirst(4);

    l1.addindex(1,19);
  

    l1.printLinkedList();
    System.out.println();
    System.out.println(l1.indeOf(4));
   

    }
}