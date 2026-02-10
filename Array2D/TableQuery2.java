package Array2D;

import java.util.Scanner;

public class TableQuery2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int[][] Arr = new int[R][C];
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                Arr[i][j] =sc.nextInt();
            }
        }
        int A = sc.nextInt();
        int B = sc.nextInt();
        int P = sc.nextInt();
        int Q = sc.nextInt();
        if (A <= 0){
            A = 1;
        }
        if (B > R){
            B = R;
        }
        if (P <= 0){
            P = 1;
        }
        if (Q > C){
            Q = C;
        }
        for (int i = A-1; i < B; i++) {
            for (int j = P-1; j < Q; j++) {
                System.out.print(Arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
