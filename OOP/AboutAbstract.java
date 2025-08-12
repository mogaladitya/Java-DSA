abstract class Cars{
    public abstract void drive();
    public abstract void playMusic();
}

abstract class Thar extends Cars{

    public void drive(){
        System.out.println(" drive");
    }   
}

class Maruti extends Thar{
    public void playMusic(){
        System.out.println(" drive");
    }   
}


public class AboutAbstract {
    public static void main(String[] args) {
        
        Cars obj = new Maruti();

        obj.playMusic();

    }
}
