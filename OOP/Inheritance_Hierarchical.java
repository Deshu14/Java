public class Inheritance_Hierarchical {

    public static void main(String args[]){
        Bird snow=new Bird();
        snow.eat();

    }

}

class Animal{
    void eat(){
        System.out.println("eats");
    }

    void breaths(){
        System.out.println("breaths");
    }
}

class Mammals extends Animal{
    void walk(){
        System.out.print("walks");
    }
}

class Fish extends Mammals{
    void swim(){
         System.out.println("swim");
    }
}

class Bird extends Fish{
    void fly(){
         System.out.println("flyes");
    }
}