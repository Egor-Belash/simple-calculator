import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        double result = 0;



        while (true) {
            double num1 = scanner.nextDouble();
            String operator = scanner.next();
            if (operator.equals("stop")) {
                break;
            }
            double num2 = scanner.nextDouble();
            if (operator.equals("+")) {
                result = num1 + num2;
            } else if (operator.equals("-")) {
                result = num1 - num2;
            } else if (operator.equals("*")) {
                result = num1 * num2;
            } else if (operator.equals("/")) {
                result = num1 / num2;
            } else {
                System.out.println("Введите оператор (+, -, *, /)");
            }

            System.out.println(num1 + operator + num2 + " = " + result);


        }
    }
}