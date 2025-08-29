package DesignPatterns.Adapter.BankAPis;

//External 3rd Party APi
public class IciciBankAPI {

    public int checkBalance() {
        System.out.println("checking balance from the icici bank api");
        return 10000;
    }

    public void sendMoney(String fromAccNo, String toAccNo) {
        System.out.println("transfering money from "+ fromAccNo+ "to"+ toAccNo +"using ICICI API");
    }
}
