public class WeakestSoldiers {

    static class Count implements Comparable<Count>{

        int count1s;
        int row; 

        Count(int count1s, int row)
        {
            this.count1s = count1s;
            this.row = row;
        }

        @Override 
        public int compareTo(Count obj){
            if(this.count1s == obj.count1s)
            {
                return this.count1s - obj.count1s;
                //accesending order        
            } else 
            {
                return this.row - obj.row;
            }
          
        }

    }
    public static void main(String[] args) {
        
    
     
}