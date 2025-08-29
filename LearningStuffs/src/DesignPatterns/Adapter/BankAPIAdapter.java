package DesignPatterns.Adapter;

public interface BankAPIAdapter {

    public int getBalance(String accNo);
    public void transferMOney(String fromAccNo, String toAccNo);


}
