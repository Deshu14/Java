public class Sorted {

    public static boolean Sort(int a[],int i){
        if(i==a.length-1){
            return true;
        }
        //i is the indx from which you want to check the array
        if(a[i]>a[i+1]){
            return false;
        }
        return Sort(a,i+1);
    }
    
    public static void main(String args[]){
        int arr[]={1,2,3,5,4};
        System.out.println(Sort(arr,0));
    }
}
