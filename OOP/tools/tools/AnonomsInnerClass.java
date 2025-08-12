package tools;

class A{ 
    public void show(){ 
        System.out.println("i am in A show"); 
    } 
} 
 
public class AnonomsInnerClass { 
    public static void main(String[] args) { 
         
        A obj = new A() { // this is Anonomus Inner class  
            public void show(){ 
                System.out.println("I am in new show"); 
            } 
            
        }; 

        A obj1 = new A() { // this is Anonomus Inner class  
            public void show(){ 
                System.out.println("I am in dfu show"); 
            } 
            
        }; 

        obj.show();
        obj1.show(); 
 
    } 
}