public class RemoveDuplicate {

    public static void duplicate(String s,int i,StringBuilder sb,boolean map[]){
        if(i==s.length()){
            System.out.print(sb);
            return;
        }

        //work
        char currChar=s.charAt(i);
        if(map[currChar-'a']==true){
            //duplicate
            duplicate(s,i+1,sb,map); 
        }else{
            map[currChar-'a']=true;
            duplicate(s,i+1,sb.append(currChar),map);
        }
    }
    
    public static void main(String args[]){
        String str="appnnacollege";
        duplicate(str,0,new StringBuilder(" "),new boolean[26]);
    }
}
