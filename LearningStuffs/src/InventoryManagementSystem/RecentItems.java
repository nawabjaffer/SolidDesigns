package InventoryManagementSystem;

import java.util.LinkedList;
import java.util.List;

public class RecentItems<T extends Item> {


    private int capacity = 10;
    private final LinkedList<T> recentItems;

    RecentItems() {
        this.recentItems = new LinkedList<>();
    }

    public void addRecentItem(T item) {
        if(recentItems.size() == capacity) {
            recentItems.removeFirst();
        }
        recentItems.addLast(item);
    }

    public void removeRecentItem() {
        if (recentItems.isEmpty()) {
            System.out.println("Error Deletion");
        } else {
            recentItems.removeLast();
        }
    }

    public T getRecentItem() {
        return recentItems.getLast();
    }

    public List<T> getRecentViewItem() {
        return recentItems.stream().toList();
    }


}
