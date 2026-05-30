import java.util.Scanner;
import java.util.Arrays;

public class ArraySmallest {
    //Smalllest number and largest number
      public static void main(String[] args) {
      int size;
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter thr size of array:");
      size=scanner.nextInt();
      int[] nums = new int[size];
      System.out.println("Enter the elememts of Array:");
      for(int i=0;i<size;i++){
        nums[i]=scanner.nextInt();
      }
      Arrays.sort(nums);
      System.out.println("Sorted array:"+Arrays.toString(nums));
      System.out.println("Smallest number among the array is: "+nums[0]);
      System.out.println("Greatest number among the array is: "+nums[nums.length-1]);
      
      //searching a number
      int target;
      System.out.println("Enter the element to found:");
      target = scanner.nextInt();
      boolean isFound=false;
    for(int j=0;j<size;j++){
        if(nums[j] == target){
          System.out.println("Element is found at index "+j);
          isFound=true;
          break;
        }
    }
    if(!isFound){
        System.out.println("Element NOT Found");
    }
    scanner.close();
    //unique number among arrays
    int[] numbers={2,1,3,1,3,4,2};
    int unique=0;
    for(int number : numbers){
      unique ^= number;
      
    }
    System.out.println("Unique number: "+unique);
  }
}