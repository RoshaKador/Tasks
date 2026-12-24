import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner i = new Scanner(System.in);

        double r1 = i.nextDouble();
        double r2 = i.nextDouble();
        double r3 = i.nextDouble();

        double a = Math.pow(2 * r3, 2);
        double b = Math.PI * Math.pow(r3, 2);
        double c = a - b;
        double e = Math.PI * (Math.pow(r2, 2) - Math.pow(r1, 2));
        double h = c + e;

        System.out.println(h);
        i.close();
    }
}
