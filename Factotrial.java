import java.util.Scanner;

public class Factotrial {
    int factotrial(int N) {
        if (N == 0) {
            return 1;
        }
        return N * factotrial(N - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Factotrial ft = new Factotrial();
        int answer = ft.factotrial(N);
        System.out.println(answer);
        sc.close();
    }
}