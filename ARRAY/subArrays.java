public class subArrays {

    public static void Pairs(int no[]){

        for(int i=0;i<no.length;i++){
            int start=i;

            for(int j=i;j<no.length;j++){  //j=i bez we also want single element
                int end=j;

                for(int k=start;k<=end;k++){
                    System.out.print(no[k]+" ");  //subarray
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int no[]={2,4,6,8,10};
        Pairs(no);
        }
}
