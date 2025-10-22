public class update_ith_bit {

    public static int clear(int n,int i){
        int bitMask=~(1<<i); 

        return n & bitMask;
    }

     public static int set(int n,int i){
        int bitMask=1<<i; 

        return n | bitMask;
    }

    public static int check(int n,int i,int newBit){
        /*/
        if(newBit==0){
            return clear(n,i);
        }else{
            return set(n,i);
        }
            */
            n=clear(n,i);
            int bitMask=newBit<<i;
            return n | bitMask;

    }

    public static void main(String args[]){
        clear(10,2);
        set(10,2);
        System.out.print(check(10,2,1));
    }
}
