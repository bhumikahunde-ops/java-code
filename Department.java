import java.util.Scanner;
enum DepartmentType{
    CSE,ISE,ECE,MECH;
}
public class Department{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your department: ");
        String name=sc.nextLine();
        DepartmentType dept=DepartmentType.valueOf(name.toUpperCase());
        System.out.println("Your department is: " +dept);
    }


}
