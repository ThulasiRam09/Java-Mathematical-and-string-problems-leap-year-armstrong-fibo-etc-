import java.util.ArrayList;
import java.util.Scanner;

class Solution{
    public static ArrayList<Float> divide(float a,float b){
        ArrayList<Float> preciseList=new ArrayList<>();
        float result=a/b;
        
        preciseList.add(result);
        //preciseList.add(("%.3f",result));
        
        return preciseList;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter value of a and b:");
        float a=scanner.nextFloat();
        float b=scanner.nextFloat();
        System.out.println(divide(a,b));
        scanner.close();
    }
}