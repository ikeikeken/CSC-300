//kenny huynh
//csc-300

import java.util.Scanner;

interface CalcValue
{
    double calculate(double b);
}

public class SqrtToPowerOf5
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        //e1 without a return statement
        CalcValue e1 = (double b) -> Math.pow(Math.sqrt(b), 5);

        //e2 with a return statement
        CalcValue e2 = (double b) ->
        {
            return Math.pow(Math.sqrt(b), 5;
        };

        //first input
        System.out.printf("Please enter the base as a type double to 2 decimal places: ");
        double base = keyboard.nextDouble();

        System.out.printf("Without using return the square root of %.2f raised to the 5TH power is %.3f%n", base, e1.calculate(base));

        //second input
        System.out.printf("Please enter the base as a type double to 2 decimal places: ");
        base = keyboard.nextDouble();

        System.out.printf("Using return the square root of %.2f raised to the 5TH power is %.3f%n", base, e2.calculate(base));

        keyboard.close();
    }
}
