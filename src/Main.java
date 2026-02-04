public class Main {
    public static void main(String[] args) {
        //creating a TextBox object. in the object we call the methods of the object class
//        var control = new UIControl();
//        control.disable();
//        System.out.println(control.isEnabled());
//        var textBox1 = new TextBox();
//        textBox1.setText();
//        System.out.println(textBox1.text().toUpperCase());

//        var textBox = new TextBox();
//        textBox.setText();
//        System.out.println(textBox);

//        var control = new UIControl(true);
//        var textBox = new TextBox();
//        show(textBox);
//        var calculator = new TaxCalculator2025(100000);
//        var report = new TaxReport(calculator);

//        public static void show(UIControl control){
//            System.out.println(control);
//        }

//       1. order placing program uncomment to operate
//        String description = Console.insertText("What is your order?");
//        double price = Console.insertNumber("Whats the price?");
//        int quantity =  Console.insertNumber("How many would want?");
//
//        var calculator = new Order(description,price,quantity);
//
//        var feedback = new OrderReport(calculator);
//        feedback.showQuantity();
//        feedback.showDescription();
//        feedback.printCharges();

//       2. weight converting program uncomment to operate
//        int weight = Console.insertNumber("Enter Weight");
//        int choice =  Console.insertNumber("Choose your Conversion 1 or 2");
//
//        var conversion = new Convert(weight,choice);
//        conversion.poundsToKilos();
//        conversion.Select();

//       3. number guessing game program uncomment to operate
        int min = Console.insertNumber("Enter initial number");
        int max = Console.insertNumber("Enter final number");

        var check = new Generate(min,max);
        check.checkNumb();
        check.getGuessNumb();
        check.guess();

    }


}