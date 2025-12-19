package Array1D;

import java.util.Scanner;

public class TrainCar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int C = sc.nextInt();
        int P = sc.nextInt();
        int K = sc.nextInt();
        int train[][] = new int[K][C+P+1];
        for (int i = 1; i <= K; i++) {
                int K1 = sc.nextInt();
                int K2 = sc.nextInt();
                int box = sc.nextInt();
            for (int j = 1; j <= C+P+1; j++) {
                if (K1 == i && K2 == j){
                    train[i][j] = box;
                }
                System.out.print(train[i][j] + " ");
            }
            System.out.println();
        }
    }
}
