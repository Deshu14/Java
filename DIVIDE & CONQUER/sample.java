public class sample {

    public static void quick(int a[],int si,int ei){
        if(si>=ei){
            return;
        }

        
    }

    public static void print(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }

    public static void main(String args[]){
        int a[]={6,3,9,5,2,8};
        quick(a,0,a.length);
        print(a);
    }
}