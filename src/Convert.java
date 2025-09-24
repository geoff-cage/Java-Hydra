public class Convert {
    private static float poundinator = 2.20462F;
    private static float kilonator =0.453592F;
    private int weight;
    private int choice;

    public Convert(int weight, int choice) {
        this.weight = weight;
        this.choice = choice;
    }

    public double kiloToPounds(){
        double kilos = weight * poundinator;
        return kilos;
    }

    public double poundsToKilos(){
        double pounds = weight * kilonator;
        return pounds;
    }
    public void Select(){
        if (choice == 1){
           System.out.println( kiloToPounds()+ "lbs");
        } else if (choice == 2) {
           System.out.println( poundsToKilos()+ "Kg");
        }else {
            System.out.println("invalid input");
        }
    }
}
