import java.util.Scanner;
class Details{
    public static void DisplayDetails(String name,int rollno){
        System.out.println("Student name: "+name);
        System.out.println("Student roll no: "+rollno);
    }
}
class Student{
    public static void main(String[] args) {
        String name;
        int rollno;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the name of the student: ");
        name=sc.nextLine();
        System.out.println("Enter the student roll no: ");
        rollno=sc.nextInt();
        Details dt=new Details();
        dt.DisplayDetails(name,rollno);


    }
}

