public class Super_Keyword {
    public static void main(String args[]){
        Child c=new Child();
        c.show();
    }
}

class Parent{
    int n=100;
}

class Child extends Parent{
    int n=200;

    void show(){
        System.out.println("Parent n = "+ super.n);
        System.out.print("child n = "+ n);
    }
}