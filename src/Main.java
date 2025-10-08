public class Main {
    public static void main(String[] args) {
        System.out.println("hello world!");

        System.out.println("\nЛаб 2");
        task1(1.5);
        task2(2.0);
        task3(0.8);
        task4(2.5);
        task5(1.2);
        task6(3.0);
        System.out.println("\nЛаб 3");
        task7(3, 2);
        task8(4.0, 2.0);
        task9(5, 3);
        task10(6.0, 3.0);
        task11(2, 4);
        task12(8, 2);
    }

    public static void task1(double x) {
        double y = 2 * Math.pow(x, 3) - 3 * Math.pow(x, 2) + 4 * x - 5;
        System.out.printf("1. y = 2x³ - 3x² + 4x - 5, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task2(double x) {
        double y = Math.cos(x) + Math.sin(x);
        System.out.printf("2. y = cos(x) + sin(x), при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task3(double x) {
        double y = 1 / (Math.pow(x, 2) + 1);
        System.out.printf("3. y = 1/(x² + 1), при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task4(double x) {
        double y = Math.abs(x) + Math.pow(x, 2);
        System.out.printf("4. y = |x| + x², при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task5(double x) {
        double y = Math.exp(x) - x;
        System.out.printf("5. y = e^x - x, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task6(double x) {
        double y = Math.log(x) / Math.log(2) + x; // log2(x) = ln(x)/ln(2)
        System.out.printf("6. y = log₂(x) + x, при x=%.2f: y=%.4f%n", x, y);
    }

    public static void task7(int a, int b) {
        int y = a * a + b * b;
        System.out.printf("1. y = %d² + %d² = %d%n", a, b, y);
    }

    public static void task8(double a, double b) {
        double y = (a + b) / (a - b);
        System.out.printf("2. y = (%.1f + %.1f)/(%.1f - %.1f) = %.4f%n", a, b, a, b, y);
    }

    public static void task9(int a, int b) {
        int y = (a * b) % (a + b);
        System.out.printf("3. y = (%d * %d) %% (%d + %d) = %d%n", a, b, a, b, y);
    }

    public static void task10(double a, double b) {
        double min = (a < b) ? a : b;
        double max = (a > b) ? a : b;
        double y = min * max;
        System.out.printf("4. y = min(%.1f,%.1f) * max(%.1f,%.1f) = %.1f%n", a, b, a, b, y);
    }

    public static void task11(int a, int b) {
        int y = (a + b) * (a - b);
        System.out.printf("5. y = (%d + %d) * (%d - %d) = %d%n", a, b, a, b, y);
    }

    public static void task12(int a, int b) {
        double y = (double)a / b + (double)b / a;
        System.out.printf("6. y = %d/%d + %d/%d = %.4f%n", a, b, b, a, y);
    }
}