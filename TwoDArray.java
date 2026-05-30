import java.util.Scanner;

public class TwoDArray{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("1st Matrix:");
        System.out.print("Enter the size of rows1:");
        int rows1=scanner.nextInt();
        System.out.print("Enter the no.of columns1:"); 
        int columns1=scanner.nextInt();
        int[][] matrix1 = new int[rows1][columns1];
        System.out.println("Enter the elements of 1st Matrix:");
        for(int i=0;i<rows1;i++){
            for(int j=0;j<columns1;j++){
               System.out.println("Enter the element at index("+i+","+j+"):");
               matrix1[i][j]=scanner.nextInt();
            }
        }

        System.out.println("2nd Matix:");
        System.out.print("Enter the size of rows2=");
        int rows2=scanner.nextInt();
        scanner.close();
        if(columns1 != rows2){
            System.out.println("Matrix Multipliaction is not possible\nColumns of 1st matrix must equal to the rows of 2nd marix.");
            return;
        }
        System.out.print("Enter the no.of columns2="); 
        int columns2=scanner.nextInt();
        int[][] matrix2 = new int[rows2][columns2];
        System.out.println("Enter the elements of  2nd Matrix:");
        for(int i=0;i<rows2;i++){
            for(int j=0;j<columns2;j++){
               System.out.println("Enter the element at index("+i+","+j+"):");
               matrix2[i][j]=scanner.nextInt();
            }
        }
        
        int[][] result = new int[rows1][columns2];
        for(int i=0;i<rows1;i++){
            for(int j=0;j<columns2;j++){
                for(int k=0;k<columns1;k++){
                    result[i][j] += matrix1[i][k]*matrix2[k][j];
                }
            }
        }
        System.out.println("Multiplication of Two Matrices: ");
        for(int i=0;i<rows1;i++){
            for(int j=0;j<columns2;j++){
                System.out.print(result[i][j]+"\t");
            }
            System.out.println();
        }
        scanner.close();
    }
}