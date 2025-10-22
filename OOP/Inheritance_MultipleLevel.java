public class Inheritance_MultipleLevel {
    
    public static void main(String args[]){
        Dogs snow=new Dogs();
        snow.eat();
        snow.legs=4;
        System.out.print(snow.legs);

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
    int legs;
}

class Dogs extends Mammals{
    String breed;
}