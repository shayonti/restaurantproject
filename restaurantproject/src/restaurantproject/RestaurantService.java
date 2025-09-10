package restaurantproject;

import java.util.ArrayList;

public class RestaurantService<T> {
    private ArrayList<T> list = new ArrayList<>();

    public void addItem(T item) {
        list.add(item);
    }

    public void showAll() {
        for (T item : list) {
            System.out.println(item);
        }
    }

    
    public void searchById(int id) {
        for (T item : list) {
            if (item instanceof Order) {
                Order o = (Order) item;
                if (o.getId() == id) {
                    System.out.println("✅ Order Found: " + o);
                    return;
                }
            }
        }
        System.out.println("❌ Order not found!");
    }
}