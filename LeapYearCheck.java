import java.util.Scanner;

public class LeapYearCheck {
    public static void main(String[] args){
        int year=0;
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter any YEAR:");
        year=scanner.nextInt();
        if((year % 4==0 && year %100 != 0)||(year %400==0)){
            System.out.println(year+ " is a Leap Year");
        }
        else { 
             System.out.println(year+ " is a NOT Leap Year");

        }
        System.out.println("Enter a number to check whether even or odd: ");
        int num=scanner.nextInt();
        String[] numCheck={"Even","Odd"};
        System.out.println(numCheck[num %2]);
        scanner.close();
    }
    
}
