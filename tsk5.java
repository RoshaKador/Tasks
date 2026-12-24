
public class tsk5 {
    public static void main(String[] args) {
        int h = 9;

        for (int i = 0; i <= h; i++) {
            int k = Math.min(i, h - i);

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < k; j++) {
                System.out.print(j);
            }

            int n = 2 * h - 1 - 2 * i - 2 * k;

            for (int j = 0; j <= n; j++) {
                System.out.print(k);
            }

            for (int j = k - 1; j >= 0; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}