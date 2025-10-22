public class Tower_Of_Hanoi {

    public static void tower(int n,char from,char to,char aux){
        if(n==0){
            return;
        }

        //move n-1 disk from rod A(from) to rod B(aux)
        tower(n-1,from,aux,to);

        //move nth disk from rod A (from) to rod C(to).
    System.out.println("move disk "+n+" from "+from+" to "+to);

    //move n-1 disk from rod B (aux) to rod C (to)
    tower(n-1,aux,to,from);
    }
    
    public static void main(String[] args){
        tower(3,'A','C','B');
    }
}
