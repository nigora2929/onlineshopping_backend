public class Product {
   private String ID;
   private String Title;
   private int Prise;
}
   public Product() {}

   public Product(String ID, String Title, int Price) {
    this.ID = ID;
}
   public String getID(String name) {
    return this.ID;
   }
   public String getTitle(String Title) {
    return this.Title;
   }
   public int getPrice(String Price) {
    return this.Price;
   }
