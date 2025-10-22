public class Shallow_Deep {
    
     public static void main(String args[]){

        Student s1=new Student();
        s1.name="Devanshu";
        s1.roll=109;
        s1.password="deshu";
        s1.marks[0]=100;
        s1.marks[1]=90;
        s1.marks[2]=95;

        Student s2=new Student(s1);
        s2.password="desha";
        s1.marks[1]=98;

        for(int i=0;i<3;i++){
            System.out.println(s2.marks[i]);
        }
    }
}

class Student{
    String name;
    int roll;
    String password;
    int marks[];
    
    // shallow copy constructor
    //s1 properties will copy to s2
    /* 
    Student (Student s1){
        marks=new int[3];
        this.name=s1.name;
        this.roll=s1.roll;
        this.marks=s1.marks;
    }
*/

    //deep copy constructor

    Student (Student s1){
        marks=new int[3];
        this.name=s1.name;
        this.roll=s1.roll;

        for(int i=0;i<marks.length;i++){
            this.marks[i]=s1.marks[i];
        }
    }

    Student(){   //default
        marks=new int[3];
        System.out.println("called");
    }

    

    
}
