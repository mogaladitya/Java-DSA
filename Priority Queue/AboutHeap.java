import java.util.ArrayList;
class Heap{
    ArrayList<Integer> arr = new ArrayList<>(); 

        public void add(int data){

            arr.add(data);

            int x = arr.size() -1; 
            int par = (x -1 )/2;

            while(arr.get(x) < arr.get(par)){
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }
        }

        
        public int peek(){
            return arr.get(0);
        }

        private void heapfify(int i){

            int left = 2*i + 1; 
            int right = 2*i + 2; 
            int minIdx = i;

            if(left < arr.size() && arr.get(left) < arr.get(minIdx)){
                minIdx = left;
            }

            if(right < arr.size() && arr.get(right) < arr.get(minIdx)){
                minIdx = right;
            }

            while (minIdx != i) { // when this condition is stop whenver the minIdx in last position
                
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);


                heapfify(minIdx);
            }

        }


        public int remove(){

            int data = arr.get(arr.size()-1);

            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1 , temp);


            arr.remove(arr.size()-1);
 
            heapfify(0);

            return data;


        }

       public  boolean isEmpty(){
            return arr.size() == 0;
        }

}

public class AboutHeap {
    public static void main(String[] args) {
       
       Heap pq = new Heap(); 

       pq.add(2);
       pq.add(1);
       pq.add(3);


       while(!pq.isEmpty()){

        System.out.println(pq.peek());
        pq.remove();


       }

    }
    



}
