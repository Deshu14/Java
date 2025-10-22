public class Sample {

     public static int clear(int n,int i){
        int bitMask=~(1<<i); 

        return n & bitMask;
    }

     public static int set(int n,int i){
        int bitMask=1<<i; 

        return n | bitMask;
    }

    public static int check(int n,int i,int bit){
        int a=bit<<i;
        return n|a;
    }
    public static void main(String args[]){
        System.out.print(check(10,2,1));
    }
}
