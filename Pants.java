public class Pants extends Product {
    // Specific instance variables for Pants
    private String size;
    private boolean hasZipper;

    // No-argument constructor
    public Pants() {
        // Calls the no-argument super constructor implicitly
        this.size = "Small";
        this.hasZipper = true;
    }

    // Parameterized constructor
    public Pants(String itemCode, double price, String size, boolean hasZipper) {
        super(itemCode, price); // Uses super() to call the superclass constructor
        this.size = size;
        this.hasZipper = hasZipper;
    }

    // Accessor methods
    public String getSize() {
        return size;
    }

    public boolean getHasZipper() {
        return hasZipper;
    }

    // Mutator methods
    public void setSize(String newSize) {
        this.size = newSize;
    }

    public void setHasZipper(boolean newHasZipper) {
        this.hasZipper = newHasZipper;
    }

    // toString() method
    public String toString() {
        // Calls the superclass toString() and adds subclass info
        return super.toString() + " Size: " + size + ", Has Zipper: " + hasZipper;
    }
}