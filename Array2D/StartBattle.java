package Array2D;

import java.util.Scanner;

public class StartBattle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        int[][] map = new int[R+1][C+1];
        for (int i = 1; i <= R; i++) {
            for (int j = 1; j <= C; j++) {
                map[i][j] = sc.nextInt();
            }
        }
        int K = sc.nextInt();
        int frist_shoot = 0;
        int mistake_shootfrist = 0;
        int other_shoot = 0;
        int other_mistake = 0;
        int mistake_shootout = 0;
        while(K > 0){
            int R1 = sc.nextInt();
            int C1 = sc.nextInt();
            boolean check_point1 = (R1 < 1) || (R1 > R);
            boolean check_point2 = (C1 < 1) || (C1 > C);
            if(check_point1 || check_point2){
                mistake_shootout++;
            }
            else{
                int currentvalue = map[R1][C1];
                        if(currentvalue > 0){
                            frist_shoot++;
                            map[R1][C1] -= 2 ;
                        }
                        else if(currentvalue == 0){
                            mistake_shootfrist++;
                            map[R1][C1] -= 2 ;
                        }
                        else if(currentvalue == -1){
                            other_shoot++;
                        }
                        else if(currentvalue== -2){
                            other_mistake++;
                        }
    
            }
            K--;
        }
        System.out.println(frist_shoot);
        System.out.println(mistake_shootfrist);
        System.out.println(other_shoot);
        System.out.println(other_mistake);
        System.out.println(mistake_shootout);
        // System.out.println("-------------------");
        // for (int i = 1; i <= R; i++) {
        //     for (int j = 1; j <= C; j++) {
        //          System.out.print(map[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        sc.close();
    }
}
