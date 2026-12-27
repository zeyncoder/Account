package account;
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Z", "123456");

        account.deposit(500);
        System.out.println();
        account.withdraw(200);


        account.showInfo();

    }
    }

