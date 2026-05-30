import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicates {
   
    public static void main(String[] args) {
        Scanner scanner = new  Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size=scanner.nextInt();
        int [] arr = new int[size];
        System.out.println("Enter the Array Elements: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=scanner.nextInt();
        }
        Arrays.sort(arr);
        int[] withoutDuplicatesArray=new int[size];

        int j=0;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] != arr[i+1]){
                withoutDuplicatesArray[j++]=arr[i];
            }
        }
        withoutDuplicatesArray[j++]=arr[size-1];
        System.out.println("Without Duplicates: ");
        for(int a :withoutDuplicatesArray){
            System.out.println(a+" ");
        }
        for(int i=0;i<j;i++){
            System.out.println(withoutDuplicatesArray[i]);
        }
        scanner.close();
    }
    
}
