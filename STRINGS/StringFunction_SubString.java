public class StringFunction_SubString {
    
    public static String subString(String str,int si,int ei){
        String subStr="";
        for(int i=si;i<ei;i++){
            subStr+=str.charAt(i);
        }
        return subStr;
    }
    public static void main(String args[]){
    String str="helloWorld";
    System.out.println(subString(str,0,5));

    //short trick
    //System.out.println(str.subString(0,5));
    }

}
