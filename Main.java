// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Scanner;
 class Solution{
    void display(int x){
        System.out.println(x);
    }
    void display(String x,int y){
                System.out.println(x+" "+y);

    }
    void display(char x,String y,int z){
                System.out.println(x+" "+y+" "+z);

    }void display(int x,double y){
         System.out.println(x+" "+y);
    }
}
class Main{
    public static void main(String[] args){
        Solution m = new Solution();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your ID: ");
        int a=sc.nextInt();
       // sc.nextLine();
         System.out.println("Enter your NAME: ");
        String b=sc.nextLine();
        //sc.next();
         System.out.println("Enter your Section: ");
        char d=sc.next().charAt(0);
         System.out.println("Enter your salary: ");
        double c=sc.nextDouble();
        
        m.display(a);
        m.display(b,a);
        m.display(d,b,a);
        m.display(a,c);
        sc.close();
    }
}