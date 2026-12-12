import java.util.Scanner;
public class matrix{
    public static void main(String[] args) {
        int i,j;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the integer: ");
        int n=sc.nextInt();
        int mat1[][]=new int[n][n];
        int mat2[][]=new int[n][n];
        int res[][]=new int[n][n];
        System.out.println("Enter the elements of matrix 1: ");
        for( i=0;i<n;i++){
            for( j=0;j<n;j++){
                mat1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the elements of matrix 2: ");
        for( i=0;i<n;i++){
            for( j=0;j<n;j++){
                mat2[i][j]=sc.nextInt();
            }
        }
        for( i=0;i<n;i++){
            for( j=0;j<n;j++){
                res[i][j]=mat1[i][j]+mat2[i][j];
            }
        }
        System.out.println("Sum of the matrices: "); 
        for( i=0;i<n;i++){
            for( j=0;j<n;j++){
                System.out.println(res[i][j] +"\t");
            }
            System.out.println();
        }
        sc.close();            



        
    }
}