class BankAccount{
    private String AccountHolder;
    private long AC_no;
    private double balance;
    public BankAccount(String AccountHolder, long AC_no, double balance){
        this.AccountHolder = AccountHolder;
        this.AC_no = AC_no;
        if(balance>=0){
            this.balance = balance;
        }
    }
    public void getAccountHolder(){
        System.out.println("account holder name is : " +" "+AccountHolder);
    }
    public void getBalance(){
         System.out.println("current balance:" +" "+balance);
        
    }
    public void deposit(int amount){
    
            balance+=amount;
      
    }
    public void withdraw(int amount){
        if(amount>0&&amount<=balance){
            balance-= amount;
            
        }else{
            System.out.println("your account is doesn't have a money");
        }
    }

}
public class BANK{
    public static void main(String args[]){
        BankAccount AC = new BankAccount("Chetan", 11033, 11000.67);
        AC.deposit(2200);
        AC.getAccountHolder();
       AC.getBalance();
       
    }
}
