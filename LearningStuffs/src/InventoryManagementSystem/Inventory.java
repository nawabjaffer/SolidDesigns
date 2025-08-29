//package InventoryManagementSystem;
//
//import InventoryManagementSystem.Exception.DuplicateItemException;
//import InventoryManagementSystem.Exception.IllegalQuantityException;
//import InventoryManagementSystem.Exception.ItemNotFoundException;
//
//import java.io.FileNotFoundException;
//import java.util.HashMap;
//import java.util.List;
//
//public class Inventory<T extends Item> {
//
//    HashMap<Integer,T> hm;
//
//    Inventory(){
//        this.hm = new HashMap<>();
//    }
//
//
//    public void addItem( T item)
//    {
//        if(hm.containsKey(item.getId())) {
////            throw new DuplicateItemException();
//        }
//        if(item.getQuantity() < 0)
////            throw new IllegalQuantityException();
//
//        hm.put(item.getId() , item);
//    }
//
//    public T removeItem(T item)
//    {
//        return hm.remove(item.getId());
//    }
//
//    public T getItem(T item)
//    {
//        if(!hm.containsKey(item.getId())) throw new ItemNotFoundException("Item not found");
//        return hm.get(item.getId());
//    }
//
//    public List<T> getAllItem()
//    {
//        return hm.values().stream().toList();
//    }
//FileNotFoundException
//
//
//
//
//}
