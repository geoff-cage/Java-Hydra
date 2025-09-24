public class TaxReport {
    private TaxCalculator calculator;

    //constructor
    public TaxReport(TaxCalculator calculator){
        this.calculator = calculator;
    }

    //method
    public void show(){
        var tax = calculator.calculateTax();
    }
}
