package Array1D;

import java.util.Scanner;

public class NeoGun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Wall[] = new int[N];
        int Wall2[] = new int[N];
        for (int i = 0; i < N; i++) {
            int n = sc.nextInt();
            Wall[i] = n;
            Wall2[i] = n;
        }
        int K = sc.nextInt();
        int N_shoot=0;
        int N_continuously=0;
        for (int i = 0; i < K; i++) {
            int X = sc.nextInt();
            int Y = sc.nextInt();
            if (X <= 0 || X > N) {
                System.out.println("Not valid");
            }
            else if(X<= N || X > 0){
                N_shoot++;
                for (int j = X; j > 0; j--) {
                    if(Y < 0){
                        continue;
                    }
                    if(Y-1 > 0 && j > 1 ){
                        N_continuously++;
                    }
                    Wall[j-1] -= Y;
                    Y--;
                }
            }
        }
        int data = sc.nextInt();
        int win = 0;
        for (int i = 0; i < N; i++) {
            System.out.print(Wall[i] + " ");

        }
        System.out.println();

        int max_damaged_area[] = new int[N];
        int max = Integer.MIN_VALUE;
        if (data == 0){
            System.out.print("");
        }
        if (data == 1){
            System.out.println(N_shoot);
            System.out.print(N_continuously);
        }
        else if(data == 2){
            for (int i = 0; i < Wall.length; i++) {
                    max_damaged_area[i] = (Wall[i]-Wall2[i])*-1;
            }

            for (int i = 0; i < max_damaged_area.length; i++) {
                if(max_damaged_area[i] > max){
                    win = i;
                    max = max_damaged_area[i];
                }
            }
            System.out.print(win+1+" ");
            for (int i = win+1; i < max_damaged_area.length; i++) {
                if(max_damaged_area[i]>=max_damaged_area[win]){
                    System.out.print(i+1 + " ");
                }
            }
        }
        sc.close();
    }
}
