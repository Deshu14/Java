public class array_as_func_argument {

    public static void update(int marks[],int notChange){
        notChange=10;
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;
        }
    }
    
    public static void main(String args[]){
        int marks[]={98,96,95};
        int notChange=5;
        update(marks,notChange);
        System.out.println(notChange);

        //print marks
        for(int i=0;i<marks.length;i++){
            System.out.print(marks[i]+ " ");
        }
        System.out.println();
    }
}
//notChange is call by value