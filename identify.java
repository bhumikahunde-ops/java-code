import java.util.*;
public class identify{
    public static void main(String[] args){
        char letter;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the charcter or number: ");
        letter=sc.next().charAt(0);
        if(letter>='A' && letter<='Z'){
            System.out.println("It is uppercase");
        }else if(letter>='a' && letter<='z'){
            System.out.println("It is lowercase");
        }else if(letter>='0' && letter<='9'){
            System.out.println("It is a digit");
        }else{
            System.out.println("It is a special character");
        }
    }
}