import java.util.Arrays;

public class RevEachWord {
    static String str(String s){
        String st = "";
        String[ ] strings = s.split(" ");
        System.out.println(Arrays.toString(strings));
        for(String string:strings){
            st += new StringBuilder(string).reverse()+" ";
        }
        return st;
    }
    //reverse a string
    static void revStr(String str){
        char[] ch = str.toCharArray();
        for(int i=ch.length-1;i>=0;i--){
            System.out.print(ch[i]);
        }
    }
    public static void main(String[] args) {
        System.out.println(str("Thu lasi Ram"));System.out.println("-------");
        revStr("GooGle");
    }
    
}
