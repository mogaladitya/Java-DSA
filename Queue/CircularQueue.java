class Queue{
    int ar[];
    int size;
    int rear;
    int front; 

    Queue(int n){
        ar = new int[n];
        size = n;
        rear = -1; 
        front = -1; 
    }

    boolean isEmpty(){
        return rear == -1 && front == -1;
    }

    boolean isFull(){
        return ((rear + 1) % size) == front;
    }

    void add(int data){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        // frist time element is add then this condition is work
        if(front == -1){
            front = 0;
        }

        rear = (rear + 1) % size;
        ar[rear] = data;
    }

    int remove(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }

        int result = ar[front];

        if(rear == front){ // only one ele is exit in queue 
            rear = front = -1;
        } else {
            front = (front + 1) % size;
        }


        return result;
    }

    int peek(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return -1;
        }

       
        return ar[front];
    }
}

public class CircularQueue {
    public static void main(String[] args) {
        Queue q = new Queue(3);

        q.add(1);
        q.add(2);
        q.add(3);

     

        System.out.println("--------------------------------------");

        q.remove();


        System.out.println("--------------------------------------");

        q.add(4);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }

    }
}
