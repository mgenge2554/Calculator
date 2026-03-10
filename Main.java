import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double first_number = 0;
        double second_number = 0;
        char operator = '+';
        boolean incorect = true;
        boolean first_correct = true;
        double answer = 0;

        System.out.println("Please input your first number");
       first_number = scanner.nextDouble();



            while (incorect) {
                System.out.println(" please enter your operator (+, -, *, /)");
                operator = scanner.next().charAt(0);

                if (operator != '+' && operator != '-' && operator != '*' && operator != '/') {
                    System.out.println("Incorrect operator, please try again");
                } else {
                    incorect = false;
                }
            }
            System.out.println("Please enter your second number");
            second_number = scanner.nextDouble();

            if (operator == '+') {
                answer = first_number + second_number;
            } else if (operator == '-') {
                answer = first_number - second_number;
            } else if (operator == '*') {
                answer = first_number * second_number;
            } else if (operator == '/') {
                answer = first_number / second_number;
            }
            System.out.println("= " + answer);
        }
    }

