class Counter{
      int count; 
      int a; 
    //we can access the static keyword without creating the object
    //A static variable is shared by all instances of the class.

    Counter(){
        count++;
    }
    // this is static block
//    static {
//         System.out.println("I am in static block");
//     }

    // static void Show(){
    //     a = 10;
    //     System.out.println("I am in show Method");
    // }

    static void Show(Counter obj){
        obj.a = 10;
        System.out.println("I am in show Method");
    }
}


public class AboutStatic {
    public static void main(String[] args){
        Counter obj1 = new Counter();
       
        //  Counter obj2 = new Counter();


        // System.out.println(obj2.count);
       

        //genrarlly static variable access throught class Name

        // System.out.println(Counter.count);

        //accessing without object is creating this method 
        // Class.forName("Counter");

    }
}
