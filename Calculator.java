import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        double num1, num2;
        int choice;

        if (args.length >= 3) {
            // Jenkins / CI mode
            num1 = Double.parseDouble(args[0]);
            num2 = Double.parseDouble(args[1]);
            choice = Integer.parseInt(args[2]);
        } else {
            // Local interactive mode
            Scanner scanner = new Scanner(System.in);

            System.out.println("=== Simple Calculator ===");

            System.out.print("Enter first number: ");
            num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            num2 = scanner.nextDouble();

            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            scanner.close();
        }

        double result;

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;

            case 2:
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }
}
