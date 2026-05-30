
import java.util.HashSet;

public class Duplicates {
   static HashSet<Integer> withoutDuplicates = new HashSet<>();
      static void remDup(int[] nums){
        for(int num:nums){
            withoutDuplicates.add(num);
        }
        
        System.out.println(withoutDuplicates);
    }
    static  HashSet<Integer> dupArray(int[] nums){
         HashSet<Integer> duplicateArray = new HashSet<>();

        for(int num: nums){
            if(!withoutDuplicates.add(num)) duplicateArray.add(num);
        }
       return duplicateArray;
    }
    public static void main(String[] args) {
        int[] nums={5,6,4,9,5,6};
        System.out.println(dupArray(nums));
        remDup(nums);
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();
        //combined method to print duplicates and remove duplicates
        int[] arr = {1,2,3,4,5,6,7,8,8,3,2,6,9,10,11,10};
        for(int a: arr){
            if(!set.add(a)) duplicates.add(a);
        }
        System.out.println("Array Without Duplicates: "+set);
        System.out.println("Dupliacte Array: "+duplicates);
    }
    
}
