import java.util.Scanner;
public class BinToInt {
    public static void main(String[] args) {
        //bin to int
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        int n = sc.nextInt();
        
        int decimalValue = 0;
        int weight = 1; // Represents 2^0, 2^1, 2^2, etc.
        
        // Process digits from right to left
        while (n > 0) {
            int lastDigit = n % 10; // Get the rightmost digit
            decimalValue += lastDigit * weight; 
            
            weight  *= 2;   // Double the weight for the next position
            n /= 10;            // Remove the rightmost digit
        }
        System.out.println(decimalValue);

        //int to bin
        System.out.print("Enter any number: ");
        int m= sc.nextInt();
        long binaryValue = 0; 
        long p = 1; // Tracks the place value (1, 10, 100, 1000...)
        
        while (m > 0) {
            int remainder = m % 2;  // Get remainder (0 or 1)
            binaryValue += remainder * p; // Place it in the correct position
            
            p *= 10;                // Move to the next decimal place value
            m /= 2;                 // Divide the number by 2
        }
        
        System.out.println(binaryValue);
        sc.close();
    }
}
