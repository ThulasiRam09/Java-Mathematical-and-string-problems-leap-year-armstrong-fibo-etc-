import java.util.Scanner;
class Rev {
    // String reverse(String sen){
    //         String reversed="";
    //         for(int i=sen.length()-1;i>=0;i--){
    //             reversed += sen.charAt(i);
    //         }
    //         return reversed;
    // }
    
}
public class Reverse {
    public static void main(String[] args) {
        //reverse words in a sentence
        String Sentence;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any String:");
        Sentence=scanner.nextLine();
        char[] c = Sentence.toCharArray();
        for(int i=c.length-1;i>=0;i--){
            System.out.print(c[i]);
        }
        //count characters in the string
        int count=0;
        String sen=Sentence.replaceAll(" ", "");
        System.out.println("\n"+sen);
        for(int i=0;i<sen.length();i++){
            count++;
        }
        System.out.println(count);
        // Rev r = new Rev();
        // System.out.println("Reversed String is: "+r.reverse(Sentence));
        // scanner.close();
        scanner.close();
    }
    
}
