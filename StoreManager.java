public class StoreManager {
  public static void main(String[] args) {

    // 1. Create a Pants object using the parameterized constructor
    Pants khakiPants = new Pants("KHAKI", 55.00, "Medium", true);
    
    // 2. Display initial state using toString()
    System.out.print("Initial State: " + khakiPants.toString());

    System.out.println("\n--------------");
    
    // 3. Use mutator methods to change values
    khakiPants.setPrice(49.99);
    khakiPants.setSize("Small");

    // 4. Use accessor methods to check changes
    System.out.println("Updated Price: $" + khakiPants.getPrice());
    System.out.println("Updated Size: " + khakiPants.getSize());

    // 5. Display final state using toString()
    System.out.println(khakiPants.toString());
  }
}
