import java.util.*;
class LargestPrimeFactor{
    static ArrayList<Integer> factors(int num){
        ArrayList<Integer> nums=new ArrayList<>();
        for(int i=2;i<=num/2;i++){
            if(num % i == 0) nums.add(i);
        }
        return nums;
    }

    static int primeFactor(List<Integer> nums){
        int largest=1;
        for(int i=0;i<nums.size();i++){
            if(isPrime(nums.get(i))) largest=nums.get(i);
        }
        return largest;
    }
    static boolean isPrime(int num){
        boolean prime=true;
        if(num<=1) prime=false;
        
        for(int i=2;i<=Math.sqrt(num);i++){
            if (num % i == 0){
                prime=false;
                break;
            } 
        }
        return prime;

    }
    //2nd method
    static int largestPrimeFactor(int n) {
    int largest = -1;

    for (int i = 2; i * i <= n; i++) {
        while (n % i == 0) {
            largest = i;
            n /= i;
        }
    }

    if (n > 1) largest = n;
    return largest;
}

    public static void main(String[] args) {
        ArrayList<Integer> num = factors(26);
        //System.out.println(num);
        System.out.println(primeFactor(num));

        System.out.println(largestPrimeFactor(26));

    }
}