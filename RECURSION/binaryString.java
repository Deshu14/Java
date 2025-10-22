public class binaryString {
    

    public static void bin(int n,int lastPlace,String s){

        if(n==0){
            System.out.println(s);
            return;
        }
        
            bin(n-1,0,s+"0");
            if(lastPlace==0){
                bin(n-1,1,s+"1");
            }
                
    }

    public static void main(String args[]){
        bin(3,0,"");
    }
}
