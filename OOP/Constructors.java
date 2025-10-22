public class Constructors {
    
    public static void main(String args[]){

        Student s1=new Student();

        Pen p=new Pen("blue");
        System.out.println(p.color);
    }
}

class Student{
    String name;

    Student(){
        System.out.println("called");
    }
    
}

class Pen{
        String color;

        Pen(String color){
            this.color=color;
        }
    }