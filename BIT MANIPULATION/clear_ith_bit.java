public class clear_ith_bit {
    public static int check(int n,int i){
        int bitMask=~(1<<i); 

        return n & bitMask;
    }

    public static void main(String args[]){
        System.out.print(check(10,1));
    }
}
