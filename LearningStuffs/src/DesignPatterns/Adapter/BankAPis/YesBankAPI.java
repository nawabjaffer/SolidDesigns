package DesignPatterns.Adapter.BankAPis;

//External 3rd Party APi
public class YesBankAPI {

    public int fetchBalance() {
        System.out.println("getting balance from the yes bank api");
        return 10000;
    }

    public void transferFunds(String fromAccNo, String toAccNo) {
        System.out.println("transfering money from "+ fromAccNo+ "to"+ toAccNo +"using YesBank API");
    }
}
