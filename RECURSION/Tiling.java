public class Tiling{

    public static int tiling(int n){ //2*n

        //base case
        if(n==0 || n==1){
            return 1;
        }

        //vertical choice
        int vertical=tiling(n-1);

        //horizontal
        int horizontal=tiling(n-2);

        return vertical+horizontal;
    }

    public static void main(String args[]){
        System.out.print(tiling(3));
    }
}