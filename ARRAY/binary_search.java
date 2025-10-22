public class binary_search {

    public static int search(int no[],int key){
        int start=0;
        int end=no.length-1;

        while(start<=end){

            int mid=(start+end)/2;

            if(no[mid]==key){
                return mid;
            }

            if(no[mid]<key){
                start=mid+1;   //right
            }

            if(no[mid]>key){
                end=mid-1;    //left
            }
        }
        return -1;
    }
    
    public static void main(String args[]){
        int no[]={2,4,6,8,10,12,14};
        int key=10;
        int a=search(no,key);
        System.out.println("index of key is "+a);
    }
}
