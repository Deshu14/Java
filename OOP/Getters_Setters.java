public class Getters_Setters {
    
    public static void main(String args[]){
        Pen p1=new Pen();  //created pen obj called p1
        p1.setColor("blue");
        System.out.println(p1.getColor());

        p1.setTip(10);
        System.out.print(p1.getTip());
    }
}

class Pen{
    private String color;
    private int tip;

    //getters
    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    //setters
    void setColor(String color){
        this.color=color;
    }

    void setTip(int tip){
        this.tip=tip;
    }
}
