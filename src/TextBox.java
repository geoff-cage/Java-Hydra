import java.util.Scanner;

public class TextBox extends UIControl{
private String text="";

// this is a constructor
    public TextBox() {
        super(true);
//        System.out.println("Textbox");
    }
    @Override
    public String toString(){
        return text;
    }

    //we create a getter to access the private string
public  String text(){
    return text;
}

   // these are a methods of the field
   // this has been modified to pass user text
    public void setText() {
        this.text = (String) insertText("Enter Text:");
    }
//    this is the initial method
//    public void setText(String text){
//        this.text = text;
//    }

    public void clear(){
        // you can choose to not put "this" as there are no parameters passed on the method
        text= "";
    }
    public static String insertText(String prompt){
        String value;
        System.out.println(prompt);
        Scanner scanner = new Scanner(System.in);
        value = scanner.next();
        return value;
    }
}
