import java.util.Scanner;

public class factorial {

    public static int fact(int n){

        int f=1;

        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;

    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=fact(a);
        System.out.println(b);
    }
}
