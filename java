import java.util.Scanner;

public class SignLanguageRecognition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SIGN LANGUAGE RECOGNITION SYSTEM =====");
        System.out.println("1. Hello");
        System.out.println("2. Thank You");
        System.out.println("3. Yes");
        System.out.println("4. No");
        System.out.println("5. Help");
        System.out.print("Enter your sign number: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Recognized Sign: HELLO");
                System.out.println("Meaning: Greeting someone.");
                break;

            case 2:
                System.out.println("Recognized Sign: THANK YOU");
                System.out.println("Meaning: Expressing gratitude.");
                break;

            case 3:
                System.out.println("Recognized Sign: YES");
                System.out.println("Meaning: Agreement.");
                break;

            case 4:
                System.out.println("Recognized Sign: NO");
                System.out.println("Meaning: Disagreement.");
                break;

            case 5:
                System.out.println("Recognized Sign: HELP");
                System.out.println("Meaning: Asking for assistance.");
                break;

            default:
                System.out.println("Invalid sign number!");
        }

        sc.close();
    }
}
