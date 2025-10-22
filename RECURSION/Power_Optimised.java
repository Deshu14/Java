public class Power_Optimised {

    public static int power(int x,int n){

        if(n==0){
            return 1;
        }
        int half=power(x,n/2)*power(x,n/2);

        //n is odd
        if(n%2!=0){
            half=x*half;
        }
        return half;
    }
    
    public static void main(String args[]){
        System.out.print(power(2,10));
    }
}
