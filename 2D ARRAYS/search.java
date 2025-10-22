import java.util.Scanner;

public class search{

    public static boolean find(int matrix[][],int key){

        for(int i=0;i<matrix.length;i++){

            for(int j=0;j<matrix[0].length;j++){

                if(matrix[i][j]==key){

                    System.out.println("found at index (" +i + "," + j+")");
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String args[]){
        int matrix[][]=new int[3][3];
        int n=matrix.length; //total rows
        int m=matrix[0].length;  //length of 1 row

        Scanner s=new Scanner(System.in);

        //input
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=s.nextInt();
            }
        }

        //output
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        find(matrix,5);

    }
}