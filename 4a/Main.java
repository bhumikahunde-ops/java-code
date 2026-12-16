import java.util.*;
public class Main{
    public static void main(String[] args) {
        int wg;
        Scanner sc=new Scanner(System.in);
        wg=sc.nextInt();
        if( wg%2==0 && wg>2){
            System.out.println("Yes");

        }else {
            System.out.println("No");
            
        }
    }
}
