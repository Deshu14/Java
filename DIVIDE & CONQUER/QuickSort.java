public class QuickSort {

    public static void quick(int a[],int si,int ei){

        if(si>=ei){
            return;
        }

        //pivot - last element
        int pidx=partition(a,si,ei);
        quick(a,si,pidx-1); //we want to sort left part of pivot element
        quick(a,pidx+1,ei);  //we want to sort right part of pivot element
    }

    public static int partition(int a[],int si,int ei){
        int pivot=a[ei];
        int i=si-1;

        for(int j=si;j<ei;j++){
            //j!=0 bez prob is divided into small parts so
            //it is nit necessary that j will begin from 0
            if(a[j]<=pivot){
                i++;
                //swap
                int temp=a[j];
                a[j]=a[i];
                a[i]=temp;
            }
        }

        //placing pivot at right position
        i++;
                //swap
                int temp=pivot;
                a[ei]=a[i];
                a[i]=temp;

                return i;
    }

    public static void print(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    
    public static void main(String args[]){
        int arr[]={6,3,9,8,2,5};
        quick(arr,0,arr.length-1);
        print(arr);
    }
}
