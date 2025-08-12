class Person {
    String name; // Instance variable
    private int age;

    public void setName(String name) { // Parameter with the same name
        this.name = name; // 'this.name' refers to the instance variable
    }

    public Person() {
        this("Unknown", 0); // Calls the parameterized constructor or also defalut constructor
    }

    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

// uses of this as pass as argument of current object
    public void display() {
        print(this); // Passes the current object to the 'print' method
    }

    public void print(Person person) {
        System.out.println("Name: " + person.name);
    }


    //returning the current object
    public Person setAge(int age) {
        this.age = age;
        return this; // Returns the current object
    }

}


public class AboutThis {
    public static void main(String[] args) {
        Person aditya = new Person(); 
        aditya.name = "Aditya Mogal";
        aditya.display();

    }
}
