package DesignPatterns.Adapter;

public class PhonePe {

    private BankAPIAdapter bank;

    private BillPayment billPayment;

    public PhonePe(BankAPIAdapter bank) {
        this.bank = bank;
        this.billPayment = new BillPayment();

    }

    public void makePayement(int amount, String accNo) {
        billPayment.payBill(amount,accNo, bank);
    }
}
