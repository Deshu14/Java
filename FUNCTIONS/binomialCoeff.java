import java.util.Scanner;

public class binomialCoeff {
    public static int fact(int n){

        int f=1;

        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;

    }

    public static int binomial(int n,int r){
        int nFact=fact(n);
        int rFact=fact(r);
        int nrFact=fact(n-r);
        int bino=nFact/(rFact*nrFact);
        return bino;
    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        fact(a);
        int c=binomial(a,b);
        System.out.print(c);
    }
}
