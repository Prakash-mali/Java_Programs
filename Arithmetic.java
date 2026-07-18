import java.util.Scanner;
public class Arithmetic {
    public static void main(String[] args) {
        
        int a = 15;
        int b = 4;

        int sum = a + b;
        System.out.println(sum);

        int diff = a - b;
        System.out.println(diff);

        int prod = a * b;
        System.out.println(prod);

        int quot = a / b;
        System.out.println(quot);

        int rem = a % b;
        System.out.println(rem);

        Scanner scanner = new Scanner(System.String.getProperties().getProperty("os.name").contains("Windows") ? "CON" : "/dev/stdin");
        System.out.println("Enter first number:");
        double num1 = scanner.nextDouble();
        System.out.println("Enter operator (+, -, *, /, %):");
        char op = scanner.next().charAt(0);
        System.out.println("Enter second number:");
        double num2 = scanner.nextDouble();
        double calcResult = 0;
        if (op == '+') calcResult = num1 + num2;
        else if (op == '-') calcResult = num1 - num2;
        else if (op == '*') calcResult = num1 * num2;
        else if (op == '/') calcResult = num1 / num2;
        else if (op == '%') calcResult = num1 % num2;
        System.out.println(calcResult);
        scanner.close();

        int incVal = 10;
        incVal++;
        System.out.println(incVal);

        int decVal = 10;
        decVal--;
        System.out.println(decVal);
    }
}


