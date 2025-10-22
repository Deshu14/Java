import java.util.Scanner;

public class operations{
    public static void main(String args[]){
        int arr[]=new int[50];
        Scanner s=new Scanner(System.in);

        //input
        arr[0]=s.nextInt();
        arr[1]=s.nextInt();
        arr[2]=s.nextInt();
        System.out.println("phy="+arr[0]);
        System.out.println("che="+arr[1]);
        System.out.println("maths="+arr[2]);

        //update
        arr[0]=100;
        System.out.println("phy="+arr[0]);

        arr[1]+=1;
        System.out.println("che="+arr[1]);
        System.out.println("length of array"+arr.length);
    }
}