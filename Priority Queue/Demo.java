import java.util.PriorityQueue;

class Info implements Comparable<Info>{
    int rank;

    Info(int rank){
        this.rank = rank;
    }
    public int compareTo(Info obj){
        return this.rank - obj.rank;
    }
}

public class Demo {
    public static void main(String[] args) {
        
      
        PriorityQueue<Info> pq = new PriorityQueue<>();

        pq.add(new Info(10));
        pq.add(new Info(1));
        pq.add(new Info(14));
        pq.add(new Info(3));

       
    }
}