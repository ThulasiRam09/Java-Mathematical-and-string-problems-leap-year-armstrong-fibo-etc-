public class RevWordsInString {
    static void revStr(String sen){
        String[] strings=sen.split(" ");
        for(int i=strings.length-1;i>=0;i--){
            System.out.print(strings[i]+" ");
        }
    }
    public static void main(String[] args) {
        revStr("I Love Java");
    }
    
}
