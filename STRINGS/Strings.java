import java.util.Scanner;

public class Strings{
    public static void main(String args[]){

        Scanner s=new Scanner(System.in);
        String a=s.next();
        System.out.println(a);

        String b=s.nextLine();
        System.out.println(b);

        //length of string
        System.out.println(a.length());
        System.out.println(b.length());
    }
}