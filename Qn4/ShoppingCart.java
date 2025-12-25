package Qn4;

public class ShoppingCart{
    
    private String itemName;
    private double itemPrice;
    private int quantity;
    
    public ShoppingCart(String itemName, double itemPrice, int quantity)
    {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        
    }
    
    public void setQuantity(int quantity)
    {
        if(quantity > 0){
            this.quantity = quantity;
        }
    }
    
    public int getQuantity()
    {
        return quantity;
    }
    
    public double calculateTotal()
    {
        return itemPrice * quantity;
    }
    
    public double calculateDiscountedTotal(double discount)
    {
        double total = calculateTotal();
        double discountAmount = (discount/ 100) * total;
        return total - discountAmount;
    }
    
    public void displayCart(){
        System.out.println("Item Name is: " + itemName);
        System.out.println("Item price is: " + itemPrice);
        System.out.println("Quantity is: " + quantity);
        System.out.println("Total Price is: " + calculateTotal());
    }
}