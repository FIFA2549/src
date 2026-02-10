package Array2D;

import java.util.Scanner;

public class TableQyery1Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();
        int Arr[][] = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                Arr[i][j] = sc.nextInt();
            }
        }

        int T = sc.nextInt();
        int Q = sc.nextInt();
        if(T == 1){
            for (int i = 0; i < C; i++) {
                if(Q-1 == -1 || Q-1>=R){
                    System.out.println("invalid Q");
                    break;
                }
                else{
                    System.out.print(Arr[Q-1][i]+" ");
                }
            }
        }
        else{
            for (int i = 0; i < R; i++) {
                if(Q-1 == -1 || Q-1>=C){
                    System.out.println("invalid Q");
                    break;
                }
                else{
                    System.out.println(Arr[i][Q-1]);
                }
            }
        }
    }
}
