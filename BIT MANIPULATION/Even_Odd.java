public class Even_Odd {
    
    public static void check(int n){
        int bitMask=1; //0001

        if((n & bitMask)==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }

    public static void main(String args[]){
        check(3);
        check(12);
    }
}
