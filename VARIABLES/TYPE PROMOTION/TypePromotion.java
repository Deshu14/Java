//import java.util.*;

public class TypePromotion {
    public static void main(String args[]){
       // Scanner s=new Scanner(System.in);
       char a='a';
       char b='b';
       System.out.println((int)b);
       System.out.println((int)a);
       System.out.println(b-a);

       short c=5;
       byte d=52;
       char e='c';
      // byte bt=c+d+e;
       byte x=(byte)(c+d+e);
       System.out.println(x);


/* 
       int y=10;
       float z=20.55f;
       long g=56;
       double u=20;
       int ans=y+z+g+u;
       System.out.print(ans);
       */
    }
}