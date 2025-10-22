
import java.util.Arrays;
import java.util.Collections;


public class Inbuilt_Sort {

     public static void print(int arr[]){

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void print(Integer a[]){

        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }

    
     public static void main(String args[]){
        int arr[]={5,4,1,3,2};
        Integer a[]={5,4,1,3,2};

        Arrays.sort(a,Collections.reverseOrder());
        //Arrays.sort(arr);
        Arrays.sort(arr,0,3);
        print(arr);
        print(a);
    }
}
