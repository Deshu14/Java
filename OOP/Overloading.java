public class Overloading {
    public static void main(String args[]){
    Calculator d =new Calculator();
    System.out.println(d.sum(1,2));
    System.out.println(d.sum((float)1.5,(float)1.5));
    System.out.println(d.sum(1,2,3));
    }
}

class Calculator{

    int sum(int a,int b){
        return a+b;
    }

    float sum(float a,float b){
        return a+b;
    }

    int sum(int a,int b,int c){
        return a+b+c;
    }
}