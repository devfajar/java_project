import java.util.Scanner;
public class calc {
    static void main(String[] args) {
        int option, num1, num2;
        Scanner scanner = new Scanner(System.in);

        System.out.println("### Calculator Application ###");
        System.out.println("### Select an option ###");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        option = scanner.nextInt();

        System.out.println("Enter your choice: ");

        System.out.print("Enter first number: ");
        num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        num2 = scanner.nextInt();

        try {
            switch (option) {
                case 1:
                    System.out.println("Addition of two numbers is: " + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Subtraction of two numbers is: " + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Multiplication of two numbers is: " + (num1 * num2));
                    break;
                case 4:
                    System.out.println("Division of two numbers is: " + (num1 / num2));
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

    }
}

