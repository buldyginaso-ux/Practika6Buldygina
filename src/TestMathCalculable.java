public class TestMathCalculable {
    public static void main(String[] args) {
        MathCalculable math = new MathFunc();

        System.out.println("Число PI: " + MathCalculable.PI);
        System.out.println("2^8 = " + math.power(2, 8));
        System.out.println("Модуль числа -7.5 = " + math.absolute(-7.5));
        System.out.println("Модуль комплексного числа 3 + 4i = " + math.complexModulus(3, 4));

        MathFunc mathFunc = new MathFunc();

        double radius = 5.0;
        System.out.println("Радиус окружности: " + radius);
        System.out.println("Длина окружности: " + mathFunc.circleLength(radius));
        System.out.println("Площадь круга: " + mathFunc.circleArea(radius));

        Complex[] complexNumbers = {
                new Complex(3, 4),
                new Complex(1, 1),
                new Complex(0, 5),
                new Complex(-2, -3)
        };

        for (Complex complex : complexNumbers) {
            double modulus = math.complexModulus(complex.getReal(), complex.getImaginary());
            System.out.println("Комплексное число: " + complex + " | Модуль: " + modulus);
        }

        double x1 = 1, y1 = 2;
        double x2 = 4, y2 = 6;
        double dist = mathFunc.distance(x1, y1, x2, y2);
        System.out.println("Расстояние между точками (" + x1 + "," + y1 + ") и (" + x2 + "," + y2 + ") = " + dist);

        System.out.println("5³ = " + math.power(5, 3));
        System.out.println("√25 = " + math.power(25, 0.5));
        System.out.println("Модуль числа -10 = " + math.absolute(-10));

        System.out.println("MathCalculable math = new MathFunc(); // Правильно");
        System.out.println("MathCalculable mc2 = new MathCalculable(); // Ошибка");
    }
}