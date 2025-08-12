import java.util.Scanner;

public class FriendsTeam{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();
        int count = 0;



        for(int i=0; i<n; i++){

            int p= sc.nextInt();
            int v = sc.nextInt();
            int s = sc.nextInt();

            int sureFriends = p + v + s;

            if(sureFriends >= 2){
                count++;
            }
        }


        System.out.println(count);

        

        
    }
}