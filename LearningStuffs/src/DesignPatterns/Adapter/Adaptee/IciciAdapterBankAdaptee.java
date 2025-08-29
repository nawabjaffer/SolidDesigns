package DesignPatterns.Adapter.Adaptee;

import DesignPatterns.Adapter.BankAPIAdapter;
import DesignPatterns.Adapter.BankAPis.IciciBankAPI;

//External 3rd Party APi
public class IciciAdapterBankAdaptee implements BankAPIAdapter {

    private IciciBankAPI bank;

    public IciciAdapterBankAdaptee(IciciBankAPI ap) {
        this.bank = ap;
    }
    @Override
    public int getBalance(String accNo) {
        return bank.checkBalance();
    }

    @Override
    public void transferMOney(String fromAccNo, String toAccNo) {
        bank.sendMoney("A-123","B-121");
    }
}
