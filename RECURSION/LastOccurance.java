public class LastOccurance {

    public static int last(int a[],int key,int i){
        if(i==a.length){
            return -1;
        }

       int found=last(a,key,i+1);
       
       if(found==-1 && a[i]==key){
        return i;
       }

       return found;
    }
    
    public static void main(String args[]){
        int arr[]={1,2,5,1,3,4};
        System.out.print(last(arr,1,0));
    }
}
