public class Product {
    // Shared instance variables
    protected String itemCode;
    protected double price;

    // No-argument constructor
    public Product() {
        this.itemCode = "N/A";
        this.price = 0.0;
    }

    // Parameterized constructor
    public Product(String itemCode, double price) {
        this.itemCode = itemCode;
        this.price = price;
    }

    // Accessor methods
    public String getItemCode() {
        return itemCode;
    }

    public double getPrice() {
        return price;
    }

    // Mutator methods
    public void setItemCode(String newItemCode) {
        this.itemCode = newItemCode;
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    // toString() method
    public String toString() {
        return "Code: " + itemCode + ", Price: $" + price + ",";
    }
}