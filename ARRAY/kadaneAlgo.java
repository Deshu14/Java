public class kadaneAlgo {

    public static void Pairs(int no[]){
        int ms=Integer.MIN_VALUE;  //maxSum
        int cs=0;  //curr sum

        for(int i=0;i<no.length;i++){
            cs+=no[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs,ms);
        }
        System.out.println("max subArray sum is "+ms);
    }
    
    public static void main(String args[]){
        int no[]={-2,-3,4,-1,-2,1,5,-3};
        Pairs(no);
        }
}
