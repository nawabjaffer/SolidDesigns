package DesignPatterns.Adapter.Adaptee;

import DesignPatterns.Adapter.BankAPIAdapter;
import DesignPatterns.Adapter.BankAPis.YesBankAPI;

//External 3rd Party APi
public class YesAdapterBankAdaptee implements BankAPIAdapter {

    private YesBankAPI bank;


    public YesAdapterBankAdaptee(YesBankAPI ap) {
        this.bank = ap;
    }

    @Override
    public int getBalance(String accNo) {
        return bank.fetchBalance();
    }

    @Override
    public void transferMOney(String fromAccNo, String toAccNo) {
        bank.transferFunds("A-123","B-121");
    }
}
