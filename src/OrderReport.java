import java.text.NumberFormat;
import java.util.Locale;

public class OrderReport {
    private final NumberFormat currency;
    private Order calculator;

    public OrderReport(Order calculator) {
        this.calculator = calculator;
        currency = NumberFormat.getCurrencyInstance(Locale.US);
    }
    public void showQuantity(){
        int quantity = (int)calculator.getQuantity();
        System.out.println("your order is "+quantity+" ");
    }
    public void showDescription(){
        String description = calculator.getDescription();
        System.out.println(description+" for the total charges of ");
    }

    public void printCharges(){
        float charges = calculator.CalculateOrder();
        System.out.println(currency.format(charges));
    }




}
