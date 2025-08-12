class Parent {
    public void ownPhone(){
        System.out.println("I have my own phone is realme");
    }
}

class Child extends Parent{
    public void ownPhone(){
        System.out.println("I have my own phone is vivo");
    }
}


public class AboutOverriding {
    public static void main(String[] args) {
        Child obj = new Child(); 
        obj.ownPhone();
    }
}