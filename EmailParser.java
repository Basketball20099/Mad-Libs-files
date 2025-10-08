import java.util.Scanner;

public class EmailParser{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your Email: ");
        String userEmail = scanner.nextLine();
        //User input

        int period = userEmail.indexOf(".");
        int atSign = userEmail.indexOf("@");
        //Meant to find these symbols in the input.

        String firstName = userEmail.substring(0, period);
        String lastName = userEmail.substring(period + 1, atSign);

        String fullName = firstName + " " + lastName;

        System.out.println(fullName);
    }

}
