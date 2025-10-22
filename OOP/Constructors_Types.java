public class Constructors_Types {
    
    public static void main(String args[]){

        Student s1=new Student();
        Student s2=new Student(109);
        System.out.println(s2.roll);

        Pen p=new Pen("blue");
        System.out.println(p.color);
    }
}

class Student{
    String name;
    int roll;

    Student(){   //default
        System.out.println("called");
    }

    Student(int roll){  //copy constructor
        this.roll=roll;
    }
    
}

class Pen{
        String color;

        Pen(String color){   //parameterised 
            this.color=color;
        }
    }
