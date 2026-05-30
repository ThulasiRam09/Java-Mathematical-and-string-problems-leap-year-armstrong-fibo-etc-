/*import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        int num;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your Number:");
        num = scanner.nextInt();
        int original=num;
        //reverse
        int reverse=0;
        while(num !=0){
            reverse = reverse*10+num%10;
            num /= 10;
        }
       String result= (original == reverse) ? " is a palindrome" : "is NOT a palindrome" ;
       System.out.println(original+" "+result);
    }
    
}*/
 import java.util.Scanner;
 
 class Pali
 {
    boolean isPalindrome(int o,int r)
    {
       return o==r;
    }
 }
public class Palindrome{
    public static void main(String[] args){
        int num;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        num=scanner.nextInt();
        int reverse=0;
        int original=num;
        while(num!= 0){
            int digit=num%10;
            reverse = reverse*10+digit;
            num /= 10;
        }

        Pali pal = new Pali();
        boolean result=pal.isPalindrome(original,reverse);
        String res=(result) ? "Is a Palindrome":"is not a palindrome";
        System.out.println(original+" "+res);
        scanner.close();
    }
}