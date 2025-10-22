public class StringCompression {

    public static String compress(String a){
        String newA="";

        for(int i=0;i<a.length();i++){
            Integer count=1;
            while(i<a.length()-1 && a.charAt(i)==a.charAt(i+1)){
                count++;
            i++;
            }
             newA+=a.charAt(i);

             if(count>1){
                newA+=count.toString();
             }
        }
        return newA;
    }
    
     public static void main(String args[]){
        String a="aaabbcccdd";
        System.out.print(compress(a));
     }
}
