public class linear_Search {

    public static int search(int no[],int key){
        for(int i=0;i<no.length;i++){
            if(no[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]){
        int no[]={2,4,6,8,10,12};
        int key=10;
        int index=search(no,key);
        if(index==-1){
            System.out.println("key not found");
        }else{
            System.out.println("key found at index "+ index);
        }
    }
}
