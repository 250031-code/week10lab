import java.util.Scanner;
public class SafeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("first num (exit for exit): ");
                String firstInput = scanner.nextLine();

                if (firstInput.equalsIgnoreCase("exit")) {
                    break;
                }

                System.out.print("Second num: ");
                String secondInput = scanner.nextLine();

                int num1 = Integer.parseInt(firstInput);
                int num2 = Integer.parseInt(secondInput);

                int result = num1/num2;
                System.out.println(result);

            } catch (ArithmeticException e) {
                System.out.println("Error - cannot divide by zero");
            } catch (NumberFormatException e) {
                System.out.println("invalid integer");
            }
        }
        scanner.close();
    }
}
