public class brute_force {
     public static void Pairs(int no[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;

        for(int i=0;i<no.length;i++){
            int start=i;

            for(int j=i;j<no.length;j++){  //j=1 bez we also want single element
                int end=j;
                currSum=0;

                for(int k=start;k<=end;k++){
                    currSum+=no[k];
                }
                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
            System.out.println();
        }
        System.out.println("max sum is "+maxSum);
    }

    public static void main(String args[]){
        int no[]={2,4,6,8,10};
        Pairs(no);
        }
}