public class RecursionEx {
    //Factorial of a number
    private static int  factorial(int  num){
        if(num <=1 ) {
            return 1;
        }
        return num*factorial(num-1); 
    }
    //Sum of n numbers
    public static int sum(int n){
        if(n == 1){
            return 1;
            }
         return n+sum(n-1);
        }
        //power of a  number
        private static long power(int n1,int n2){
            if(n2 == 0){
                return 1;
            }
            return n1*power(n1,n2-1);
        }
        //print numbers from n to 1
        private static void print(int number){
            if(number ==0){
                return;
            }
            System.out.println(number);
            print(number-1);
        }
        //fibonacci
        private static int fibonacci(int digit){
            if(digit <= 1){
                return digit;
            }
            return fibonacci(digit-1)+fibonacci(digit-2);
        }
    public static void main(String[] args) {
        System.out.println("Factorial of a the give number is: "+factorial(6));
        System.out.println("Sum of n numbers is: "+sum(10));
        System.out.println("Power is: "+power(3,3));
        print(10);
        System.out.println("Fibbonacci is: "+fibonacci(6));
    }
    
}
