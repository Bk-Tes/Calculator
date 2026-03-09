
import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Enter operation");
        char operation = Scanner.next().charAt(0);
        ;
        switch (operation) {
            case '+' -> {
                System.out.println("Enter first number");
                Double first = Scanner.nextDouble();
                System.out.println("Enter second number");
                Double second = Scanner.nextDouble();
                Double sum = first + second;
                System.out.println("the sum of two numbers is" + sum);

            }
            case '-' -> {
                System.out.println("Enter first number");
                Double first = Scanner.nextDouble();
                System.out.println("Enter second number");
                Double second = Scanner.nextDouble();
                Double Difference = first - second;
                System.out.println("the Difference of two numbers is" + Difference);


            }
            case '*' -> {
                System.out.println("Enter first number");
                Double first = Scanner.nextDouble();
                System.out.println("Enter second number");
                Double second = Scanner.nextDouble();
                Double Multiplication = first * second;
                System.out.println("the Multiplication of two numbers is" + Multiplication);
            }
            case '/' -> {

                System.out.println("Enter first number");
                Double first = Scanner.nextDouble();
                System.out.println("Enter second number");
                Double second = Scanner.nextDouble();
                Double Division = first / second;
                if (second==0) {

                        System.out.println("no division by zero");
                    }


                    else {

                        System.out.println("the Division of two numbers is" + Division);}

                }

            }

            Scanner.close();

        }
    }
