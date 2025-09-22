import java.util.Scanner;

public class Discount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the purchase amount: ");
        double amount = scanner.nextDouble();
        double discount = 0;


        if (amount > 5000) {
            discount = amount * 0.10; // 10% discount
        } else if (amount > 1000) { // No need to check <=5000 since previous condition covers >5000
            discount = amount * 0.05; // 5% discount
        } else {
            discount = 0; // No discount for amount <= 1000
        }

        double finalAmount = amount - discount;


        System.out.println("Original Amount: $" + amount);
        System.out.println("Discount: $" + discount);
        System.out.println("Final Amount: $" + finalAmount);

        scanner.close();
    }
}