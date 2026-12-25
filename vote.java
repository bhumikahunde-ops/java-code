import java.util.*;
public class vote {
    public static void main(String[] args){
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age: ");
        num=sc.nextInt();
        if(num>=18){
            System.out.println("Your eligible to vote");
        }else{
            System.out.println("Your not eligible to vote");
        }
    }
}
