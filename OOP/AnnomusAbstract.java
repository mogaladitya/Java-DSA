abstract class A{

    public abstract void firstName();
           
}


public class AnnomusAbstract {
    public static void main(String[] args) {
        
        A obj = new A(){
            public void firstName(){
                System.out.println("Aditya");
            }
        };

        obj.firstName();

    
    }
}