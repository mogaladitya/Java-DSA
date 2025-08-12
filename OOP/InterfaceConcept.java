interface A{
    void run();
}

interface B extends A{
    void walk();
}

class Human implements B{
    public void run(){
        System.out.println("i am running");
    }

    public void walk(){
        System.out.println("i am walking");
    }       
}


public class InterfaceConcept {
    public static void main(String[] args) {
        A obj = new Human();
        obj.walk();   // this not working it is simillar as class
    }
}
