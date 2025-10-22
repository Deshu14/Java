public class Interfaces {
    
    public static void main(String args[]){
        
        Queen q=new Queen();
        q.moves();
      /* 
        Document d=new Document();
        d.print();
        d.show();
        */
    }
}

interface ChessPlayer{
    void moves();
}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.print("all directions");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.print("horizontal n vertical directions");
    }
}

class King implements ChessPlayer{
    public void moves(){
        System.out.print("all directions 1 step");
    }
}


//Multiple inheritance


    /* 

    interface Printable {
    void print();
}

interface Showable {
    void show();
}

// A class implementing multiple interfaces

class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing document");
    }

    public void show() {
        System.out.println("Showing document");
    }
}

*/