import java.util.Scanner;

public class primeRange {

     public static boolean Prime(int n){
       for(int i=2;i<=Math.sqrt(n);i++){
        if(n%i==0){
            return false;
        }
       }
       return true;
    }

    public static void range(int n){
        for(int i=2;i<=n;i++){
            if(Prime(i)){
                System.out.println(i);
            }
        }
        System.out.println();
    }
    
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        range(a);
    }
}
