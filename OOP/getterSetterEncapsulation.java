/*
  using getter and setter we can access private part of code and also update in 
  genarally people mine if we can access/upadate public part of code 
  it ans very easy yes but public part is normal to access
 */
// it is also about encapusulation
class Person{
    private String name;
    private int age;
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    } 
}

public class getterSetterEncapsulation{
    public static void main(String[] args) {
        
        Person Raju = new Person();
        Raju.setName("Rajendra");

        System.out.println(Raju.getName());
        System.out.println(Raju.getAge());


        // Raju.name = "ram";
        //we cant do that because of name is private part of code
    }
}