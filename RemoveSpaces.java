public class RemoveSpaces {
    static String str(String s){
        String st = "";
        for(char c:s.toCharArray()){
            if(c != ' ') st+=c;
        }
        return st;
    }
    public static void main(String[] args) {
        System.out.println(str("Thula Si Ram"));
    }
    
}
