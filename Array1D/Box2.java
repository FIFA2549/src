package Array1D;

import java.util.Scanner;

public class Box2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Curreny[] = new int[N];
        int Box[] = new int[N];
        for (int i = 0; i < N; i++) {
            Curreny[i] = sc.nextInt();
            Box[i] = 0;
        }
        int K = sc.nextInt();
        for (int i = 0; i < K; i++) {
            int type = sc.nextInt();

            if(type == 1){
                int Q = sc.nextInt();
                int P = sc.nextInt()-1;
                if(Box[P] + Q <= Curreny[P]){
                    Box[P] += Q;
                    System.out.println(Box[P]);
                }
                else{
                    System.out.println(-1);
                }
            }
            else{
                int Q = sc.nextInt();
                int remain = Q;
                int lastBox = N-1;
                for (int j = 0; j < N && remain>0; j++) {
                    if(Box[j] >= remain){
                        Box[j] -= remain;
                        remain = 0;
                        lastBox = j;
                    }else{
                        remain -= Box[j];
                        Box[j] = 0;
                        lastBox = j;
                    }
                }
                if(remain == 0){
                    System.out.println((lastBox + 1) +" "+ Box[lastBox]);
                }
                else{
                    System.out.println(N + " 0");
                }
            }
        }
    }
}
