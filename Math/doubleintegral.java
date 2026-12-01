
public class DoubleIntegral {

    public static double f(double x, double y) {
        return x * x + y * y;
    }

    public static double calculate(double a, double b,
                                   double c, double d,
                                   int nx, int ny) {

        double hx = (b - a) / nx;
        double hy = (d - c) / ny;

        double sum = 0;

        for (int i = 0; i < nx; i++) {
            double x = a + (i + 0.5) * hx;

            for (int j = 0; j < ny; j++) {
                double y = c + (j + 0.5) * hy;

                sum += f(x, y);
            }
        }

        return sum * hx * hy;
    }

    public static void main(String[] args) {

        double result = calculate(
            0, 2,
            0, 3,
            1000, 1000
        );

        System.out.println("Double integral = " + result);
    }
}
