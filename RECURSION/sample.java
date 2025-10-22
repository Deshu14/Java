public class sample{
    
    public static void tower(int n,char from,char temp,char dest){
        if(n==0){
            return;
        }

        tower(n-1,from,dest,temp);
        System.out.println("move disk "+from+" to "+dest);
        tower(n-1,temp,from,dest);
        //c b a
        //a c b
    }

    public static void main(String args[]){
        tower(3,'A','B','C');
    }
}
