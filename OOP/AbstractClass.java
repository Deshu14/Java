public class AbstractClass {
    
    public static void main(String args[]){

        Horse h=new Horse();
        h.eat();
        h.walk();
        System.out.println(h.color);

        Chicken c=new Chicken();
        c.eat();
        c.walk();

        Mustang my=new Mustang();
    }
}

//super class const is called first

abstract class Animal{
    String color;

    Animal(){
        //color="brown";
        System.out.println("animal constructor called");
    }

    void eat(){
        System.out.println("animal eats");
    }

    abstract void walk();

    //walk implementation depends on horse and chicken
}


class Horse extends Animal{

    Horse(){
        System.out.println("horse constructor called");
    }
    void walk(){
        System.out.println("4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("mustang constructor called");
    }
}

class Chicken extends Animal{
    void walk(){
        System.out.println("2 legs");
    }
}