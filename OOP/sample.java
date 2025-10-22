public class sample {
    public static void main(String args[]){
        Student s=new Student();
        s.name="devanshu";
        s.roll=109;
        s.password="deshu";
        s.marks[0]=98;
        s.marks[1]=95;
        s.marks[2]=90;

        Student s1=new Student(s);
        s.marks[2]=96;

        for(int i=0;i<3;i++){
            System.out.println(s1.marks[i]);
        }
    }
}

class Student{
    String name;
    int roll;
    String password;
    int marks[];
    Student(Student s){
        marks=new int[3];
        this.marks=s.marks;
    }

    Student(){
        marks=new int[3];
        System.out.println("called");
    }
}