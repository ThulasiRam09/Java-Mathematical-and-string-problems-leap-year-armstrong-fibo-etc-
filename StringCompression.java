public class StringCompression {
    private static String strCom(String s){
        String sc="";int c=1;
        for(int i=0;i<s.length();i++){
            
            if(i+1<s.length() && s.charAt(i) == s.charAt(i+1)){
                c++;
            }else {
                sc += s.charAt(i)+""+c;
                c=1;
            }
        }
        return sc;
    }
    public static void main(String[] args) {
        System.out.println(strCom("aaabbc"));
    }
    
}
