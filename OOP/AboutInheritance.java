class AdvCal extends Calc{

    public int multi(int a, int b){
        return a * b;
    }

    public int div(int a, int b){
        return a / b;
    } 
}


class Calc{

    public int add(int a, int b){
        return a + b;
    }

    public int sub(int a, int b){
        return a - b;
    } 
}


public class AboutInheritance {
    public static void main(String[] args) {
        AdvCal obj = new AdvCal(); 

        int ans1 = obj.add(1,3);
        int ans2 = obj.multi(3,4);

        System.out.println(ans1 + " " + ans2);
        
    }
}
