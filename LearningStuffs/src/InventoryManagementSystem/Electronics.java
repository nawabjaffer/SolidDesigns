package InventoryManagementSystem;

import java.util.Date;

public class Electronics extends Item{

    private Date warranty;

    public Electronics(int id, String name, Long price, int quantity, Date warranty) {
        super(id,name,price,quantity);
        this.warranty = warranty;
    }

    public Date getWarranty() {
        return warranty;
    }

    public void setWarranty(Date warranty) {
        this.warranty = warranty;
    }
}
