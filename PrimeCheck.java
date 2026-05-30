class PrimeCheck{
    public static void main(String[] args){
        int number=7;
        boolean isPrime = true;
    
        if(number <= 1){
            isPrime=false;
        }else{
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }if(isPrime){
            System.out.println(number+" is a PRIME Number.");
        }else{
            System.out.println(number+" is  NOT a PRIME Number.");   
        }

    //prime numbers from 1 to 20
    for(int k=1;k<=20;k++){
        isPrime(k);
    }

    }           
    public static void isPrime(int num){
        if(num <= 0){
            System.out.println(num +" is  NOT a Prime Number.");
        }else{
            for(int i=2;i<=Math.sqrt(num);i++){
                if(num % i == 0){
                    System.out.println(num +" is  NOT a Prime Number.");
                    return;
                }
            }
        }
        System.out.println(num+ " is A Prime Number.");
    }
}
        
