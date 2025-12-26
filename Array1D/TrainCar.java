package Array1D;

import java.util.Scanner;

public class TrainCar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int C = sc.nextInt();
        int P = sc.nextInt();
        int K = sc.nextInt();
        int check_t = 0;
        int train[] = new int[C+1];
        int train1[] = new int[P+1];
        for (int i = 0; i < K; i++) {
            int K1 = sc.nextInt();
            int K2 = sc.nextInt();
            int box = sc.nextInt();
            for (int j = 1; j <= C; j++) {
                if (K1 == 1 && K2 == j) {
                    check_t = train[j] + box;
                    if (check_t <= 50) {
                        train[j] = check_t;
                        check_t = 0;
                    }
                }
                System.out.print(train[j] + " ");
            }
            for (int l = 1; l <= P; l++) {
                if (K1 == 2 && K2-C == l) {
                    check_t = train1[l] + box;
                    if (check_t <= 60) {
                        train1[l] = check_t;
                        check_t = 0;
                    }
                }
                System.out.print( train1[l] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
