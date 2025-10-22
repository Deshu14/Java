public class powerOf_2 {

    public static boolean check(int n){
        return (n & (n-1))==0;
    }
    
    public static void main(String args[]){
        System.out.print(check(7));
    }
}
