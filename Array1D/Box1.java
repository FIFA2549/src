package Array1D;
import java.util.Scanner;

import java.util.Scanner;

public class Box1 {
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
            int sel = sc.nextInt();
            int countItem = sc.nextInt();
            int position = sc.nextInt()-1;

            if(sel == 1){
                if(Box[position] + countItem <= Curreny[position]){
                    Box[position] += countItem;
                    System.out.println(Box[position]);
                }
                else{
                    System.out.println("-1");
                }
            }
            else {
                if(Box[position] >= countItem){
                    Box[position] -= countItem;
                    System.out.println(Box[position]);
                }
                else{
                    System.out.println("-1");
                }
            }
        }
    }
}
