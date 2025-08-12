class A{

    int name;

    public void show(){
        System.out.println(" I am in show");
    }

    static class B{

        public void config(){
            System.out.println("I am in Config");
        }
    }
}


public class AboutInnerClass {

    static class Inner{
        int name; 

    }
    
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        // A.B obj1 = obj.new B();
        // obj1.config();


        A.B obj1 = new A.B();

        obj1.config();

        Inner obj2 = new Inner();
        obj2.name = 10;
    }
}
