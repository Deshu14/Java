
public class sample{

    public static void search(int a[][]){
        int startRow=0;
        int endRow=a.length-1;
        int startCol=0;
        int endCol=a[0].length-1;

        while(startRow<=endRow && startCol<=endCol){
            //top
            for(int j=startCol;j<=endCol;j++){
                System.out.print(a[startRow][j]+" ");
            }

            //right
            for(int i=startRow+1;i<=endRow;i++){
                System.out.print(a[i][endCol]+" ");
            }

            //bottom
            for(int j=endCol-1;j>=startCol;j--){
                System.out.print(a[endRow][j]+" ");
            }

            //left
            for(int i=endRow-1;i>startRow;i--){
                System.out.print(a[i][startCol]+" ");
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }

    public static void main(String args[]){
        int matrix[][]={{1,2,3},
                        {5,6,7},
                        {9,10,11}};
        search(matrix);
    }
}