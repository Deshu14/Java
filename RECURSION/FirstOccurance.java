public class FirstOccurance {

    public static int first(int a[],int key,int i){
        if(i==a.length){
            return -1;
        }

        if(a[i]==key){
            return i;
        }
        
        return first(a,key,i+1);
    }
    
    public static void main(String args[]){
        int arr[]={1,2,5,3,4};
        System.out.print(first(arr,5,0));
    }
}
