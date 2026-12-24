public class tsk4 {

    static boolean check(long n) {
        if (n < 100) {
            return true;
        }

        int a = (int) (n % 10);
        n /= 10;

        int b = (int) (n % 10);
        n /= 10;

        int d = b - a;
        boolean x = true;
        boolean y = true;

        while (n > 0) {
            int c = (int) (n % 10);

            if (c - b != d) {
                x = false;
            }

            if (c * a != b * b) {
                y = false;
            }

            a = b;
            b = c;

            n /= 10;
        }

        return x || y;
    }

    static long count(long n) {
        long r = 0;

        for (long i = 1; i <= n; i++) {
            if (check(i)) {
                r++;
            }
        }

        return r;
    }

    public static void main(String[] args) {
        long a = 10;
        long b = 1000;

        long r = count(b) - count(a - 1);

        System.out.println(r);
    }
}