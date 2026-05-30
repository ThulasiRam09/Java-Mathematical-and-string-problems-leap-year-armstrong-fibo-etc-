
import java.util.Scanner;
public class VowelAndCon {
    

   static  String isVowel(char c) {
        // code here
        if(c=='a' || c =='e'|| c=='i'|| c=='o'|| c=='u' || c=='A' || c =='E'|| c=='I'|| c=='O'||c=='U')
        {
            return "YES";
        }else{
            return "NO";
        }
   }
   static String countVowAndCon(String str){
        int volcount=0,concount=0;
        for(char c:str.toCharArray()){
            if("aeiouAEIOU".indexOf(c) != -1 ) volcount++;
            else concount++;
        }
        return "Vowels count: "+volcount+"\nConsonants Count: "+concount;

   }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Character: ");
        char c=sc.nextLine().charAt(0);
        System.out.println(isVowel(c));
        System.out.println("-----------");
        System.out.println(countVowAndCon("Thulasiram"));
        sc.close();
    }

}

