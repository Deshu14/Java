public class StringFunction_Compare {
    
    public static void main(String args[]){
        String s1="Devanshu";
        String s2="Devanshu";
        String s3=new String("Devanshu");

        if(s1==s2){
            System.out.println("equal");
        }else{
            System.out.print("not equal");
        }


        if(s1==s3){
            System.out.println("equal");
        }else{
            System.out.println("not equal");
        }

        if(s1.equals(s3))
        {
            System.out.println("equal");
        }else{
            System.out.print("not equal");
        }
    }
}
