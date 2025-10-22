public class Sorted_Rotated {

    public static int search(int a[],int n,int si,int ei){
        if(si>ei){
            return -1;
        }
        
        int mid=si+(ei-si)/2;

        if(a[mid]==n){
            return mid;
        }

        //mid on L1

        if(a[si]<=a[mid]){

            //case a: left
            if(a[si]<=n && n<=a[mid]){
                return search(a,n,si,mid-1);
            }else{
                //case b:right
                return search(a,n,mid+1,ei);
            }
        }

        //mid on L2
        else{
            //case c: right
            if(a[mid]<=n && n<=a[ei]){
                return search(a,n,mid+1,ei);
            }else{
                //case d:left
                return search(a,n,si,mid-1);
            }
        }
    }
    
    public static void main(String args[]){
        int arr[]={4,5,6,7,0,1,2};
        int n=0;
        System.out.print(search(arr,n,0,arr.length-1));
    }
}
