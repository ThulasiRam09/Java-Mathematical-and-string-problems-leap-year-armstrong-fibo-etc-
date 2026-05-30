public class LargestNo {
    public static void main(String[] args) {
        int a=1,b=50,c=10;
        if( a>b && a>c){
            System.out.println(a+" is the largest Number");
        }else if(b>a && b>c){
             System.out.println(b+" is the largest Number");

        }else{
             System.out.println(c+" is the largest Number");

        }
        for(int i=1;i<=5;i++){
            for(int j=1;j<=10;j++){
                System.out.println(i+"x"+j+" = "+(i*j));
            }
            System.out.println("--------------------");
        }
    int k=6;
    while(k<=10){
        int l=1;
        while(l<=5){
            System.out.println(k+"x"+l+" = "+(k*l));
            l++;
        }
        System.out.println("---------------");
        k++;
    }
    }}
