import java.util.Scanner;

public class champagnetower {

    public static double champagneTower(int poured, int query_row, int query_glass) {
        double[][] dp = new double[101][101]; // Default values are 0.0
        dp[0][0] = poured;

        for (int i = 0; i <= query_row; i++) {
            for (int j = 0; j <= i; j++) {
                if (dp[i][j] >= 1.0) {
                    double overflow = dp[i][j] - 1.0;
                    double split = overflow / 2.0;

                    dp[i + 1][j]     += split; // Left glass below
                    dp[i + 1][j + 1] += split; // Right glass below

                    dp[i][j] = 1.0; // Cap current glass at 1
                }
            }
        }

        return dp[query_row][query_glass];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter amount poured: ");
        int poured = scanner.nextInt();

        System.out.print("Enter query row: ");
        int query_row = scanner.nextInt();

        System.out.print("Enter query glass: ");
        int query_glass = scanner.nextInt();

        double result = champagneTower(poured, query_row, query_glass);
        System.out.printf("Amount in glass at (%d, %d): %.6f\n", query_row, query_glass, result);
    }
}
