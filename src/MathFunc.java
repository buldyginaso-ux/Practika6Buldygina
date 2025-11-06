public class MathFunc implements MathCalculable {

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double complexModulus(double real, double imaginary) {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    public double absolute(double number) {
        return Math.abs(number);
    }

    public double circleLength(double radius) {
        return 2 * PI * radius;
    }

    public double circleArea(double radius) {
        return PI * power(radius, 2);
    }

    public double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(power(x2 - x1, 2) + power(y2 - y1, 2));
    }
}