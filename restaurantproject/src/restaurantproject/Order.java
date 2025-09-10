package restaurantproject;


public class Order extends MenuItem {
    private int quantity;

    public Order(int id, String name, double price, int quantity) {
        super(id, name, price);
        this.quantity = quantity;
    }

    
    public int getQuantity() {
        return quantity;
    }

    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return super.toString() + " x " + quantity + " = $" + (getPrice() * quantity);
    }
}