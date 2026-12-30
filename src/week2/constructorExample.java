package week2;

class Bank{
    int amount;

    void deposit(int amount){
        this.amount = amount;
    }

    void CheckBalance(){
        System.out.println(amount);
    }
}
public class constructorExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.CheckBalance();
    }
}
