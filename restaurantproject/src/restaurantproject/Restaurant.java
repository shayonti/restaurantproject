package restaurantproject;



public class Restaurant {
    private String name;
    private String location;

    public Restaurant(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }

    public void showDetails() {
        System.out.println("Restaurant: " + name + " | Location: " + location);
    }
}