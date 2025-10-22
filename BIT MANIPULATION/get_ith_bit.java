public class get_ith_bit {
    
    public static int check(int n,int i){
        int bitMask=1<<i; 

        if((n & bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }

    public static void main(String args[]){
        System.out.print(check(10,1));
    }
}
