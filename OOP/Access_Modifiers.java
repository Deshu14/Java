public class Access_Modifiers {
    
    public static void main(String args[]){

        BankAccount acc=new BankAccount();

        acc.username="Devanshu";
        acc.setPassword("Deshu");

        System.out.print(acc.username);
        System.out.print(acc.password);
    }
}

class BankAccount{
    public String username;
    private String password;

    public void setPassword(String pwd){
        password=pwd;
    }
    
}