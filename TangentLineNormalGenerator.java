/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tangentlinenormalgenerator;

import java.util.Scanner;

/**
 *
 * @author huawei
 */
public class TangentLineNormalGenerator {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   TANGENT & NORMAL LINE GENERATOR");
        System.out.println("========================================");
        System.out.println("Calculus 1 - Limits and Derivatives");

        TangentNormalGenerator generator =
            createGenerator(input);

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Calculate Tangent and Normal");
            System.out.println("2. Perform Parametric Sweep");
            System.out.println("3. Change Function and Parameters");
            System.out.println("0. Exit");
            System.out.println("===============================");

            choice = readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1:
                    displayResults(generator);
                    break;

                case 2:
                    double[] values =
                        generateSweepValues(generator.getX0());

                    generator.performSweep(values);
                    break;

                case 3:
                    generator = createGenerator(input);
                    System.out.println(
                        "Function parameters updated successfully!"
                    );
                    break;

                case 0:
                    System.out.println(
                        "\nThank you for using the program!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please select 0-3."
                    );
            }

        } while (choice != 0);

        input.close();
    }        

    // 1. Read a valid integer
    public static int readInt(Scanner input, String message) {

        while (true) {
            System.out.print(message);

            if (input.hasNextInt()) {
                return input.nextInt();
            }

            System.out.println("Error: Please enter a valid integer.");
            input.next();
        }
    }

    // 2. Read a valid finite double
    public static double readDouble(
            Scanner input, String message) {

        while (true) {
            System.out.print(message);

            if (input.hasNextDouble()) {
                double value = input.nextDouble();

                if (Double.isFinite(value)) {
                    return value;
                }
            } else {
                input.next();
            }

            System.out.println(
                "Error: Please enter a valid finite number."
            );
        }
    }

    // 3. Display available functions
    public static void displayFunctions() {

        System.out.println("\n===== AVAILABLE FUNCTIONS =====");
        System.out.println("1. Quadratic:     f(x) = ax^2 + bx + c");
        System.out.println("2. Cubic:         f(x) = ax^3 + bx^2 + cx + d");
        System.out.println("3. Sine:          f(x) = sin(ax + b)");
        System.out.println("4. Cosine:        f(x) = cos(ax + b)");
        System.out.println("5. Exponential:   f(x) = e^(ax + b)");
        System.out.println("6. Logarithmic:   f(x) = ln(ax + b)");
        System.out.println("===============================");
        System.out.println("Note: Trigonometric inputs use radians.");
    }

    // 4. Create the mathematical model
    public static TangentNormalGenerator createGenerator(
            Scanner input) {

        displayFunctions();

        int type;

        do {
            type = readInt(input, "\nSelect function (1-6): ");

            if (type < 1 || type > 6) {
                System.out.println("Please select from 1 to 6.");
            }

        } while (type < 1 || type > 6);

        System.out.println("\nEnter the function coefficients:");

        double a = readDouble(input, "Enter coefficient a: ");
        double b = readDouble(input, "Enter coefficient b: ");
        double c = readDouble(input, "Enter coefficient c: ");
        double d = readDouble(input, "Enter coefficient d: ");

        double x0 = readDouble(
            input, "\nEnter the point x0: "
        );

        return new TangentNormalGenerator(
            type, a, b, c, d, x0
        );
    }

    // 5. Display tangent and normal calculations
    public static void displayResults(
            TangentNormalGenerator generator) {

        try {

            double x0 = generator.getX0();
            double y0 = generator.getY0();
            double slope = generator.getTangentSlope();

            System.out.println("\n======================================");
            System.out.println("       TANGENT AND NORMAL RESULTS");
            System.out.println("======================================");

            System.out.printf("Point x0:             %.4f%n", x0);
            System.out.printf("Function value f(x0): %.4f%n", y0);
            System.out.printf("Tangent slope:        %.4f%n", slope);

            System.out.println("\nTANGENT LINE:");
            System.out.println(generator.getTangentEquation());

            System.out.println("\nNORMAL LINE:");
            System.out.println(generator.getNormalEquation());

            if (Math.abs(slope) < 1e-10) {
                System.out.println(
                    "The tangent is horizontal and the normal is vertical."
                );
            } else {
                System.out.printf(
                    "Normal slope: %.4f%n", -1.0 / slope
                );
            }

            System.out.println("======================================");

        } catch (IllegalArgumentException |
                 ArithmeticException e) {

            System.out.println("\nCalculation Error: " + e.getMessage());
        }
    }

    // 6. Generate values for the parametric sweep
    public static double[] generateSweepValues(double x0) {

        double[] values = new double[11];

        for (int i = 0; i < values.length; i++) {
            values[i] = x0 - 5 + i;
        }

        return values;
    }
}


