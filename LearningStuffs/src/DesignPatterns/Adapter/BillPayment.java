package DesignPatterns.Adapter;

public class BillPayment {

    public void payBill(int amount, String accNo, BankAPIAdapter bank) {
        if(amount < bank.getBalance(accNo)) {
            System.out.println("Transferred successfully");
        } else {
            System.out.println("Transferred failled");
        }
    }
}
