public class Order {
    private String description;
    private double price;
    private double quantity;

    public Order(String description, double price, double quantity){
        this.description =description;
        this.price =price;
        this.quantity = quantity;

    }

    public float CalculateOrder(){
        float bill = (float)(price*quantity);
        return bill;
    }

    public String getDescription() {
        return description;
    }

    public double getQuantity() {
        return quantity;
    }


}
