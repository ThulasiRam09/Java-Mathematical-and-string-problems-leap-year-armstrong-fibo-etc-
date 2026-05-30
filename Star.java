class Star{
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=( 2 * i -1);k++){
                    System.out.print(i);
                }System.out.println();
            
    }
    }
}
// public class Star {

//     public static void main(String[] args) {
//         // Defines the total number of rows in the pyramid
//         final int N = 5;

//         // Outer loop: Iterates through each row, from 1 to N
//         for (int i = 1; i <= N; i++) {

//             // First inner loop: Prints the leading spaces
//             // The number of spaces decreases as the row number (i) increases.
//             // Example: Row 1 (i=1) gets 4 spaces (5-1)
//             for (int j = 1; j <= N - i; j++) {
//                 System.out.print(" ");
//             }

//             // Second inner loop: Prints the number 'i'
//             // The number of digits printed is (2*i - 1).
//             // Example: Row 3 (i=3) prints the digit '3' (2*3 - 1 = 5) times.
//             for (int k = 1; k <= (2 * i - 1); k++) {
//                 // We print the current row number 'i'
//                 System.out.print(i);
//             }

//             // Move the cursor to the next line for the next row
//             System.out.println();
//         }
//     }
// }