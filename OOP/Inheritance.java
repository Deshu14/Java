public class Inheritance {
    

    public static void main(String args[]){
        Fish shark=new Fish();
        shark.eat();
        shark.breaths();
        shark.swim();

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

class Fish extends Animal{

    void swim(){
        System.out.println("fins");
    }
}
