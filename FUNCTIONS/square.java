import java.util.Scanner;

public class square{

    public static void pattern(int a){

        for(int i=0;i<a;i++){
            for(int j=0;j<a;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    
    public static void main(String args[]){
        Scanner s =new Scanner(System.in);
        int a=s.nextInt();
        pattern(a);
    }
}