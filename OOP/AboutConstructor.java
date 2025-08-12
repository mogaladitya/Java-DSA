class Human{
    public String name;

    Human(){
        System.out.println("I am in constructor...");
    }

    Human(String firstName, String lastName){
        System.out.println(firstName);
        System.out.println(lastName);
    }

    // static{
    //     System.out.println("I am in static block");
     
    // }

    // void print(){
    //     System.out.println("My name is aditya");
    // }
}


public class AboutConstructor {  
    public static void main(String[] args) {
        Human obj = new Human();
        
        Human obj2 = new Human("Aditya", " Mogal");

        // obj.name = "aditya";
        // System.out.println(obj.name);

        // new Human().print(); // this anonmyous object

    }
}   
