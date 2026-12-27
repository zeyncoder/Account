package account;

public class BankAccount {
    private String ownerName;
    private final String accountNumber;
    private double balance;

    public BankAccount(String ownerName, String accountNumber) {
       setOwnerName(ownerName);
        this.accountNumber = accountNumber;
        this.balance = 0;
    }
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName==null||ownerName.isEmpty()){
            System.out.println("Owner name cannot be empty!");
        }
        else {
            this.ownerName = ownerName;

        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }



    public double getBalance() {
        return balance;
    }



    public void deposit(double amount){
        if (ownerName==null||ownerName.isEmpty()){
            System.out.println("Owner name cannot be empty!");
            return;
        }
        System.out.println("Balance " + balance);
        if (amount>0){
            balance+=amount;
            System.out.println("Deposit " + amount);
            System.out.println("Balance " + balance);
            System.out.println("Deposit successful!");
        }else {
            System.out.println("Amount must be greater than 0!");
        }


    }
    public void withdraw(double amount){
        if (ownerName==null||ownerName.isEmpty()){
            System.out.println("Owner name cannot be empty!");
            return;
        }
        System.out.println("Balance " + balance);
        if(amount<=0){
            System.out.println("Amount must be greater than 0!");

        }else if (amount>balance){
            System.out.println("Insufficient balance!");
        }else {
            balance-=amount;
            System.out.println("Amount " + amount);
            System.out.println("Balance " + balance);
            System.out.println("Withdrawal successful!");


        }
    }

    public void showInfo() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }





}
