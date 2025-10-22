public class MergeSort{

    public static void merge(int a[],int si,int ei){
        if(si>=ei){
            return;
        }
        //mid
        int mid=si+(ei-si)/2;
        //left
        merge(a,si,mid);
        //rigth
        merge(a,mid+1,ei);

        //merge
        mrg(a,si,mid,ei);
    }

    public static void mrg(int a[],int si,int mid,int ei){
        //left(0,3)=4    right(4,6)=3    6-0+1=7
        int temp[]=new int[ei-si+1];

        int i=si;  //iterator for left part
        int j=mid+1;  //iterator for right part
        int k=0;  //iterator for temp arr

        while(i<=mid && j<=ei){
            if(a[i]<a[j]){
                temp[k]=a[i];
                i++;
            }else{
                temp[k]=a[j];
                j++;
            }
            k++;
        }

        //left part end but elements in right

        //left part
        while(i<=mid){
            temp[k++]=a[i++];
        }

        //right part
        while(j<=ei){
            temp[k++]=a[j++];
        }

        //copy temp to original array
        for(k=0, i=si;k<temp.length;k++,i++){
            a[i]=temp[k];
        }
    }

    public static void print(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[]={6,3,9,5,2,8};
        merge(arr,0,arr.length-1);
        print(arr);
    }
}