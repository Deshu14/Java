public class convert{

    //Binary to decimal

    /* 
    public static void conv(int n){
        int myNo=n;
        int pow=0;
        int dec=0;
        while(n>0){
            int lastDig=n%10;
            dec=dec+(lastDig*(int)Math.pow(2, pow));
            pow++;
            n/=10;
        }
        System.out.print(myNo+"= "+dec);
    }
    public static void main(String args[]){
        conv(101);
    }
        */


        //Decimal to binary
        public static void conv(int n){
            int myNo=n;
             int pow=0;
             int binaryNo=0;
             while(n>0){
                int rem=n%2;
                binaryNo=binaryNo+(rem*(int)Math.pow(10, pow));
                pow++;
                n/=2;
             }
             System.out.print(myNo+"= "+binaryNo);
}
public static void main(String args[]){
        conv(7);
    }
}