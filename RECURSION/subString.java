public class subString {

    public static int sub(String s,int i,int j){
        if(i==s.length()){
            return 0;
        }

        if(j==s.length()){
            return sub(s,i+1,i+1);
        }

        int count=0;

        if(s.charAt(i)==s.charAt(j)){
            count++;
        }

        return count+sub(s,i,j+1);
    }

    public static void main(String args[]){
        System.out.print(sub("abcab",0,0));
    }
}
