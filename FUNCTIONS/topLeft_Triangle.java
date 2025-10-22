public class topLeft_Triangle {
    
    public static void pattern(int a){

        for(int i=0;i<a;i++){
            for(int j=0;j<a-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    public static void main(String args[]){
        int a=5;
        pattern(a);
    }
}