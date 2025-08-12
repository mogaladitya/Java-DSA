class A {
    public String to(){
         return "Hello A"; 
    }
}

class B extends A{
    public String to(){
        return "Hello B"; 
   }
}

public class ObjectClass {
    public static void main(String[] args) {
        
        B obj = (B) new A();

        System.out.println(obj.to());
    }
}
