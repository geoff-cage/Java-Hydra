public class TaxCalculator2025 implements TaxCalculator  {
    private double taxableIncome;

    //constructor to initialize the field
    public TaxCalculator2025(double taxIncome) {
        this.taxableIncome = taxIncome;
    }

    //method to calculate the tax
    @Override
    public double calculateTax(){
        return taxableIncome * 0.3;
    }
}
