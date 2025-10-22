public class pairs {

    public static void Pairs(int no[]){

        for(int i=0;i<no.length;i++){  //2,4,6,8,10
            int curr=no[i];

            for(int j=i+1;j<no.length;j++){
                System.out.print("("+curr+","+no[j]+")");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int no[]={2,4,6,8,10};
        Pairs(no);
        }
}
