public class largest_no {

    public static int largest(int no[]){
        int large=Integer.MIN_VALUE;    //ini large to -infinity
        int small=Integer.MAX_VALUE;    //ini large to +infinity



        for(int i=0;i<no.length;i++){
            if(large<no[i]){
                large=no[i];
            }
            if(small>no[i]){
                small=no[i];
            }
        }
        System.out.println("smallest no is "+small);
        return large;
    }
    public static void main(String args[]){
        int no[]={2,5,6,8,9};
        int b=largest(no);
        System.out.print("largest no is "+b);
    }
}
