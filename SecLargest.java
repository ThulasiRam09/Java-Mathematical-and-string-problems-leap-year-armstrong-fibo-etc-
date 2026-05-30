import java.util.Scanner;

public class SecLargest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] arr=new int[3];
        int i=0;
        while(i<arr.length){
        for(int k=0;k<arr.length;k++){
            while(s.hasNextInt()){
                int x=s.nextInt();
                arr[i]=k;
                i++;
        } 
        }
    }
        for(int j=0;j<arr.length;j++){
            System.out.println(arr[j]);
        }
        System.out.println();
    }
    
}
