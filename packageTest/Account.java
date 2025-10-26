package packageTest;

public class Account {
    private String id ;
    private String name ;
    private int balance  ;

    public Account(String id ,String name){
        this.id = id ;
        this.name = name ;
    }

    public Account(String id ,String name , int balance){
        this.id = id ;
        this.name = name ;
        this.balance =balance ;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name){
        this.name = name ;
    }

    public void setBalance(int balance){
        this.balance = balance ;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount){
        balance = balance + amount ;
        return balance ;
    }

    public int debit(int amount ){
        if(balance<amount){
            System.out.println("the amount more than balance");
            return balance ;
        }
        else {
            balance = balance - amount ;
            return balance;
        }
    }

    public int transferTo(Account another , int amount){
        if(balance<amount){
            System.out.println("the amount more than balance");
            return balance ;
        }
        else{
            balance = balance - amount ;
            another.credit(amount);
            return balance ;
        }


    }
    public String toString(){
        return "\n\naccount id :"+id + "\nname : " +name +"\nthe balance is : "+ balance + "\n\n";
    }
}
