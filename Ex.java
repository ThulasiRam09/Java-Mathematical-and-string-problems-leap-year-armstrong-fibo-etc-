//import java.util.InputMismatchException;
import java.util.Scanner;
class Divisible{
    public void isDivisible(int num){
        int rem=num %3;
        if(num % 3 == 0){
            System.out.println(num+" is divisible by 3.");
        }else{
            System.out.printf("%d is NOT Divisible by 3 and the remainder is %d",num,rem);
        }
    }
}

public class Ex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1,n2;
            System.out.println("Enter numbers");
            n1=scanner.nextInt();
            n2=scanner.nextInt();
        if(n1 == n2){
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal.");
        }
        System.out.print("Enter any Number: ");int num=scanner.nextInt();
        Divisible div = new Divisible();div.isDivisible(num);

        scanner.close();
    }
    
}
