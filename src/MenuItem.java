public class MenuItem {
    private String name;
    private String description;
    private double price;
    private String category;
    private int points;

    public MenuItem(String name, String description, double price, String category, int points) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.points = points;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getPoints() { return points; }

    @Override
    public String toString() {
        return name + " - " + description + " - EGP " + price +
                " (Earns " + points + " points) - (" + category + ")";
    }
}