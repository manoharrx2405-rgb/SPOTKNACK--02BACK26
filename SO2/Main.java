import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] items = new String[3];
        int[] quantity = new int[3];
        int[] price = new int[3];

        int total = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter item name: ");
            items[i] = sc.next();

            System.out.print("Enter quantity: ");
            quantity[i] = sc.nextInt();

            System.out.print("Enter price: ");
            price[i] = sc.nextInt();

            total = total + (quantity[i] * price[i]);
        }

        double gst = total * 18 / 100.0;
        double service = total * 5 / 100.0;

        double finalBill = total + gst + service;

        System.out.println("\n----- BILL -----");

        for (int i = 0; i < 3; i++) {
            System.out.println(items[i] + " " +
                quantity[i] + " " + price[i]);
        }

        System.out.println("Total = " + total);
        System.out.println("GST 18% = " + gst);
        System.out.println("Service Charge 5% = " + service);
        System.out.println("Final Bill = " + finalBill);

        sc.close();
    }
}