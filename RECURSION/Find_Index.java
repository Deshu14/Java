public class Find_Index{

    public static void search(int a[],int n,int i){
        if(i==a.length){
            return;
        }

        if(a[i]==n){
            System.out.print(i+" ");
        }
        search(a,n,i+1);
    }

    public static void main(String args[]){
        int arr[]={3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key=2;
        search(arr,key,0);
    }
}