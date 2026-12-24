import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p1 = sc.nextInt();
        int n1 = sc.nextInt();
        int p2 = sc.nextInt();
        int n2 = sc.nextInt();
        int m = sc.nextInt();

        int max = 0;

        for (int i = 0; i <= n1; i++) {
            int cost1 = i * p1;
            if (cost1 > m) break;

            int left = m - cost1;
            int j = left / p2;
            if (j > n2) j = n2;

            int total = i + j;
            if (total > max) max = total;
        }

        System.out.println(max);
    }
}