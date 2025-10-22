public class prefixSum {
     public static void Pairs(int no[]){
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
        int prefix[]=new int[no.length];

        prefix[0]=no[0];
        //calculate prefix array
        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+no[i];  
        }

        for(int i=0;i<no.length;i++){
            int start=i;

            for(int j=i;j<no.length;j++){  //j=1 bez we also want single element
                int end=j;
                currSum= start==0 ? prefix[end] :prefix[end]-prefix[start-1];

                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
        }
        System.out.println("max sum is "+maxSum);
    }

    public static void main(String args[]){
        int no[]={2,4,6,8,10};
        Pairs(no);
        }
}