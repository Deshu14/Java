public class clear_last_iBits {
    
    public static int check(int n,int i){
        int bitMask=(~0)<<i;
        return n & bitMask;
    }

    public static void main(String args[]){
        System.out.print(check(15,2));
    }
}
