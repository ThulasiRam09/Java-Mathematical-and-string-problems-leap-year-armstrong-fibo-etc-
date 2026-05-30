import java.util.ArrayList;

public class FibonnaciDivBy3or5 {
        public static void main(String[] args) {
        int num=10;
        int n1=0, n2=1;
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Fibonacci Series are: ");
        for(int i=1;i<=num;i++){
            int temp=n1+n2;
            n1=n2;
            n2=temp;
           // System.out.println(n1);
            list.add(n1);
        }
        System.out.println(list);
        System.out.println("---------------------------------");
        System.out.println("Numbers divisible by either 3 or 5 are: " );
        for(int i=0;i<list.size();i++){
            if(list.get(i) % 3 == 0 || list.get(i) % 5 == 0){
                System.out.println(list.get(i));
            }
        }
    }
}
