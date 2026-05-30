import java.util.Scanner;

public class ASCII {
    public static void main(String[] args) {
        System.out.println("ASCII values for CAPITAL Letters from A to Z are : ");
        for (char c ='A';c<='Z';c++){
            System.out.println(c+" : "+(int)c);
        }
        System.out.println("ASCII values for small Letters from a to z are : ");
        for (char c ='a';c<='z';c++){
            System.out.println(c+" : "+(int)c);
        }
        System.out.println("ASCII values for Numbers  from 0 to 9 are : ");
        for (char c ='0';c<='9';c++){
            System.out.println(c+" : "+(int)c);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age  = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your name:");
        String n =sc.nextLine();
        System.out.println("you are "+age+" years old\n your name is :"+n);
        sc.close();
    }
    
}
