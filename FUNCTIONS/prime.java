
/* 
import java.util.Scanner;

public class prime {

    public static boolean Prime(int n){
       boolean isPrime=true;
       for(int i=2;i<=n-1;i++){
        if(n%i==0){
            isPrime=false;
        }
       }
       return isPrime;
    }

    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        
        System.out.print(Prime(a));
    }
    
}
*/


//Optimised method

import java.util.Scanner;

public class prime {

    public static boolean Prime(int n){
       for(int i=2;i<=Math.sqrt(n);i++){
        if(n%i==0){
            return false;
        }
       }
       return true;
    }

    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        System.out.print(Prime(a));
    }
    
}