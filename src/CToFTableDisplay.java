public class CToFTableDisplay {
    public static void main(String[] args) {
        System.out.printf("%6s %10s\n", "Celsius", "Fahrenheit");
        System.out.println("----------------------------------------");
        for(int c = -100; c <= 100; c++)
        {
            double f = CtoF(c);
            System.out.printf("%6d %10.2f\n", c, f);
        }
    }
    public static double CtoF(double celsius)
    {
        double fahrenheit = (celsius * 9/5) + 32;
        return fahrenheit;

    }
}
