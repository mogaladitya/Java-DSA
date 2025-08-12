class Queue{
    int ar[];
    int size;
    int rear; 

    Queue(int n){
        ar = new int[n];
        size = n;
        rear = -1; 
    }

    boolean isEmpty(){
        return rear == -1;
    }

    void add(int data){
        if(rear == size-1){
            System.out.println("Queue is full");
            return;
        }

        rear = rear+1; 
        ar[rear] = data;
    }

    int remove(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }

        int front = ar[0];

        for(int i=0; i<rear; i++){
            ar[i] = ar[i+1];
        }
        rear = rear - 1; 
        return front;
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }

        int front = ar[0];
        return front;
    }
}

public class Intro{
    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);    

        q.remove();
        
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}