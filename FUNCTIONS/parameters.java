import java.util.*;

public class parameters{

    public static int cal(int a,int b){  //parameters or formal parameters   func definition
        int sum=a+b;
       return sum;
    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int Sum=cal(a,b);   //arguments  or actual parameters    func call
        System.out.print(Sum);
    }
}


/*
 public class parameters{

    public static void cal(int a,int b){
        int sum=a+b;
        System.out.print(sum);
    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        cal(a,b);
    }
}
 */