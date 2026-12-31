public class MenuItem {
   private String itemName;
   private double price;

   public MenuItem(String itemName, double price) {
      this.setItemName(itemName);
      this.setPrice(price);
   }

   public String getItemName() {
      return itemName;
   }

   public void setItemName(String itemName) {
      if (itemName == null && itemName.trim().isEmpty()) {
        throw new IllegalArgumentException("Item name cannot be empty.");
      } 
      this.itemName = itemName.trim();
   }

   public double getPrice() {
      return price;
   }

   public void setPrice(double price) {
      if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
        throw new IllegalArgumentException("Price must be a valid positive number.");
      }
    this.price = price;
   }
}