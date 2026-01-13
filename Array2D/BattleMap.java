package Array2D;

import java.util.Scanner;

public class BattleMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();         
        int C = sc.nextInt(); 
        int[][] Map = new int[R+1][C+1];
        for (int rol = 1; rol <= R; rol++) {
            for (int col = 1; col <= C; col++) {
                Map[rol][col] = sc.nextInt();
            }
        }
        int K = sc.nextInt();
        System.out.println(K);
        for (int rol = 1; rol <= R; rol++) {
            for (int col = 1; col <= C; col++) {
                System.out.print(Map[rol][col] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
