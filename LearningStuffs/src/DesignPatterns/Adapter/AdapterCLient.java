package DesignPatterns.Adapter;

import DesignPatterns.Adapter.Adaptee.YesAdapterBankAdaptee;
import DesignPatterns.Adapter.BankAPis.YesBankAPI;

public class AdapterCLient {

    public static void main(String[] args) {

        YesBankAPI yesBankAPI = new YesBankAPI();
        BankAPIAdapter bank = new YesAdapterBankAdaptee(yesBankAPI);
        BillPayment billPayment = new BillPayment();
        PhonePe p= new PhonePe(bank);

    }
}
