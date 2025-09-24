import java.util.Scanner;

public class Console {
    private static Scanner scanner = new Scanner(System.in);

public static String insertText(String information){
    String word;
    System.out.println(information);
    word = scanner.next();
    return word;

}
public static int insertNumber(String intel){
    int number;
    System.out.println(intel);
    number = scanner.nextInt();
    return number;
}
}
