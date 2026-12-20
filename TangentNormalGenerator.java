/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tangentlinenormalgenerator;

/**
 *
 * @author huawei
 */
public class TangentNormalGenerator {
    
    // 1. Private Encapsulated Attributes
    private int functionType;
    private double a;
    private double b;
    private double c;
    private double d;
    private double x0;

    // 2. Default Constructor
    public TangentNormalGenerator() {
        this.functionType = 1;
        this.a = 1.0;
        this.b = 0.0;
        this.c = 0.0;
        this.d = 0.0;
        this.x0 = 1.0;
    }

    // 3. Parameterized Constructor
    public TangentNormalGenerator(int functionType,
            double a, double b, double c,
            double d, double x0) {

        setFunctionType(functionType);
        setA(a);
        setB(b);
        setC(c);
        setD(d);
        setX0(x0);
    }

    // 4. Validated Setters
    public void setFunctionType(int functionType) {
        if (functionType < 1 || functionType > 6) {
            System.out.println("Invalid function type. Defaulting to 1.");
            this.functionType = 1;
        } else {
            this.functionType = functionType;
        }
    }

    public void setA(double a) {
        if (!Double.isFinite(a)) {
            System.out.println("Invalid coefficient a. Defaulting to 1.");
            this.a = 1.0;
        } else {
            this.a = a;
        }
    }

    public void setB(double b) {
        if (!Double.isFinite(b)) {
            System.out.println("Invalid coefficient b. Defaulting to 0.");
            this.b = 0.0;
        } else {
            this.b = b;
        }
    }

    public void setC(double c) {
        if (!Double.isFinite(c)) {
            System.out.println("Invalid coefficient c. Defaulting to 0.");
            this.c = 0.0;
        } else {
            this.c = c;
        }
    }

    public void setD(double d) {
        if (!Double.isFinite(d)) {
            System.out.println("Invalid coefficient d. Defaulting to 0.");
            this.d = 0.0;
        } else {
            this.d = d;
        }
    }

    public void setX0(double x0) {
        if (!Double.isFinite(x0)) {
            System.out.println("Invalid x0. Defaulting to 1.");
            this.x0 = 1.0;
        } else {
            this.x0 = x0;
        }
    }

    // 5. Accessors (Getters)
    public int getFunctionType() {
        return functionType;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public double getD() {
        return d;
    }

    public double getX0() {
        return x0;
    }

    // 6. Check Mathematical Domain
    public boolean isInDomain(double x) {
        if (!Double.isFinite(x)) {
            return false;
        }

        if (functionType == 6) {
            return (a * x + b) > 0;
        }

        return true;
    }

    // 7. Evaluate the Function f(x)
    public double evaluateFunction(double x) {

        if (!isInDomain(x)) {
            throw new IllegalArgumentException(
                "Input is outside the function domain."
            );
        }

        double result;

        switch (functionType) {
            case 1:
                // Quadratic: ax^2 + bx + c
                result = a * x * x + b * x + c;
                break;

            case 2:
                // Cubic: ax^3 + bx^2 + cx + d
                result = a * x * x * x
                       + b * x * x + c * x + d;
                break;

            case 3:
                // Sine: sin(ax + b)
                result = Math.sin(a * x + b);
                break;

            case 4:
                // Cosine: cos(ax + b)
                result = Math.cos(a * x + b);
                break;

            case 5:
                // Exponential: e^(ax+b)
                result = Math.exp(a * x + b);
                break;

            case 6:
                // Natural Logarithm: ln(ax+b)
                result = Math.log(a * x + b);
                break;

            default:
                throw new IllegalStateException(
                    "Unknown function type."
                );
        }

        if (!Double.isFinite(result)) {
            throw new ArithmeticException(
                "Function result is outside the supported range."
            );
        }

        return result;
    }

    // 8. Evaluate the First Derivative f'(x)
    public double evaluateDerivative(double x) {

        if (!isInDomain(x)) {
            throw new IllegalArgumentException(
                "Input is outside the function domain."
            );
        }

        double result;

        switch (functionType) {
            case 1:
                // f'(x) = 2ax + b
                result = 2 * a * x + b;
                break;

            case 2:
                // f'(x) = 3ax^2 + 2bx + c
                result = 3 * a * x * x + 2 * b * x + c;
                break;

            case 3:
                // f'(x) = a cos(ax+b)
                result = a * Math.cos(a * x + b);
                break;

            case 4:
                // f'(x) = -a sin(ax+b)
                result = -a * Math.sin(a * x + b);
                break;

            case 5:
                // f'(x) = a e^(ax+b)
                result = a * Math.exp(a * x + b);
                break;

            case 6:
                // f'(x) = a / (ax+b)
                result = a / (a * x + b);
                break;

            default:
                throw new IllegalStateException(
                    "Unknown function type."
                );
        }

        if (!Double.isFinite(result)) {
            throw new ArithmeticException(
                "Derivative result is outside the supported range."
            );
        }

        return result;
    }

    // 9. Get the Function Value at x0
    public double getY0() {
        return evaluateFunction(x0);
    }

    // 10. Get the Tangent Slope
    public double getTangentSlope() {
        return evaluateDerivative(x0);
    }

    // 11. Generate Tangent Line Equation
    public String getTangentEquation() {

        double y0 = getY0();
        double m = getTangentSlope();

        return String.format(
            "y = %.4f(x - %.4f) + %.4f",
            m, x0, y0
        );
    }

    // 12. Generate Normal Line Equation
    public String getNormalEquation() {

        double y0 = getY0();
        double m = getTangentSlope();

        if (Math.abs(m) < 1e-10) {
            return String.format("x = %.4f", x0);
        }

        double normalSlope = -1.0 / m;

        return String.format(
            "y = %.4f(x - %.4f) + %.4f",
            normalSlope, x0, y0
        );
    }

    // 13. Parametric Sweep Using Array and Loop
    public void performSweep(double[] values) {

        System.out.println();
        System.out.println("========== PARAMETRIC SWEEP ==========");

        System.out.printf(
            "%12s %12s %12s %12s%n",
            "x", "f(x)", "f'(x)", "Normal Slope"
        );

        System.out.println(
            "--------------------------------------------------"
        );

        for (double x : values) {

            try {
                double fx = evaluateFunction(x);
                double slope = evaluateDerivative(x);

                String normalSlope;

                if (Math.abs(slope) < 1e-10) {
                    normalSlope = "Undefined";
                } else {
                    normalSlope = String.format(
                        "%.4f", -1.0 / slope
                    );
                }

                System.out.printf(
                    "%12.4f %12.4f %12.4f %12s%n",
                    x, fx, slope, normalSlope
                );

            } catch (IllegalArgumentException |
                     ArithmeticException e) {

                System.out.printf(
                    "%12.4f %12s %12s %12s%n",
                    x, "Invalid", "Invalid", "Invalid"
                );
            }
        }

        System.out.println(
            "=================================================="
        );
    }
}

