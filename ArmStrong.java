import java.util.Scanner;

class Solution{
    public void ArmstrongNumber(int num){
        int ori=num;
        double digits=String.valueOf(num).length();
        int result=0;
        while(num != 0){
            double digit = num %10;
            result +=(int) Math.pow(digit,digits);
            num /= 10;
        }
        if(ori == result){
            System.out.println(ori+" is a ArmStrong");
        }
        else{
            System.out.println(ori+" is Not a Armstrong");
        }
    }
}

public class ArmStrong{
    static boolean isArmStrong(int num){
        int a=num;
        int digits=String.valueOf(num).length();
        double sum=0;
        while(num > 0){
            int d = num % 10;
            sum += Math.pow(d,digits);
            num /= 10;
        }
        return sum==a;
    }
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);   
        System.out.println("ENTER A NUMBER:");
        int number=scanner.nextInt();
        Solution s = new Solution();
        s.ArmstrongNumber(number);
        scanner.close();
        System.out.println("-------");
        System.out.println(isArmStrong(153) ? "Armstrong" : "Not a Armstrong");
    }
}