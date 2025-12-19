package Array1D;

import java.util.Scanner;

public class SimplePoker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Arr[][] = new int[N][10];
        int[][] p = new int[N][5];
        for (int i = 0; i < N; i++) {
            for (int j = 1; j <= 5; j++) {
                int poker = sc.nextInt();
                Arr[i][poker] += 1;
                p[i][j-1] = poker;
            }
        }
        for (int i = 0; i < N; i++) {
            int sum = 0;
            int []p1 = new int[2];
            boolean com = true;
            for (int j = 1; j <= 9; j++) {
                if (Arr[i][j] == 3) {
                    System.out.println("Triple of " + j);
                    com = false;
                    break;
                } else if (Arr[i][j] == 4) {
                    System.out.println("Four of a Kind of "  + j);
                    com = false;
                    break;
                }
                if (Arr[i][j] == 2) {
                    p1[sum] = j;
                    sum += 1;
                }
            }
            if(sum == 1){
                System.out.println("One Pair of" + " " + p1[0]);
                com = false;
            }
            else if(sum == 2){
                for (int j = 0; j < 5; j++) {
                    if(p1[0] == p[i][j]){
                        System.out.println("Two Pair of "+p1[0] + " and "+p1[1]);
                        com = false;
                        break;
                    } else if (p1[1] == p[i][j]) {
                        System.out.println("Two Pair of "+p1[1] + " and " +p1[0]);
                        com = false;
                        break;
                    }
                }
            }
            if(com){
               System.out.println("No Combination"); 
            }
        }
        sc.close();
    }
}
