import java.util.Scanner;
public class Distance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter no.of Steps: ");int count=scanner.nextInt();
        System.out.print("Enter the Direction Only Left or Right(1 for Left ) and (2 for Right): ");
        int direction=scanner.nextInt();
        int origin=0;int initialPostion=0;
        scanner.close();
        if(direction == 1){
            origin -= count;
        }else if(direction == 2){
            origin += count;
        }else{
            System.out.println("InValid Direction.must enter either 1 or 2 Only.");
            return;
        }
        System.out.println("("+origin+","+initialPostion+").");

        
    }
    
}
