public class Static_Keyword {
    
    public static void main(String args[]){
        Student s=new Student();
        s.schoolName="DAV";

        Student s1=new Student();
        System.out.println(s1.schoolName);

        Student s2=new Student();
        s2.schoolName="PMPS";
        //now school name for s,s1,s2 become pmps

        Student s4=new Student();
        System.out.print(s.schoolName);
    }
}

class Student{
    static String schoolName;
}
