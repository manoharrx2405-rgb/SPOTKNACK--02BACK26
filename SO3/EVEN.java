import java.util.Scanner;

public class EVEN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter an even number: ");
        int num = sc.nextInt();

        while (num % 2 != 0) {
            System.out.println("That's not an even number.");
            System.out.print("Please try again. ");
            num = sc.nextInt();
        }

        System.out.println("You entered a valid even number: " + num + ".");

        sc.close();
    }
}