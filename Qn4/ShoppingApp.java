package Qn4;

public class ShoppingApp{
    public static void main(String[] args){
        ShoppingCart source = new ShoppingCart("Bubble Tea", 200, 10);
        
        source.displayCart();
        source.setQuantity(5);
        System.out.println("Updated Quantity: " + source.getQuantity());
        
        System.out.println("Total Price of the item is:" + source.calculateTotal());
        System.out.println("Discounted Price (10%) is :" + source.calculateDiscountedTotal(10));
        
    }
}