public class class_obj{

    public static void main(String args[]){
        Pen p1=new Pen();  //created pen obj called p1
        p1.setColor("blue");
        System.out.println(p1.color);

        p1.setTip(10);
        System.out.print(p1.tip);
    }
}

class Pen{
    String color;
    int tip;

    void setColor(String newColor){
        color=newColor;
    }

    void setTip(int newTip){
        tip=newTip;
    }
}

