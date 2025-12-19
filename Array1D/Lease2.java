package Array1D;

import java.util.Scanner;

public class Lease2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ct_year = sc.nextInt();
        int hi_year[] = new int[ct_year];
        for (int i = 0; i < ct_year; i++) {
            hi_year[i] = sc.nextInt();
        }
        int year = sc.nextInt();
        for (int i = 0; i < ct_year; i++) {
                hi_year[i] += year-1;
        }
        int y = sc.nextInt();
        while (y > 0) {
            int y_year = sc.nextInt();
            boolean hasEmpty = false;
            for (int i = 0; i < ct_year; i++) {
                if(hi_year[i] < y_year){
                    System.out.print(i+1 + " ");
                    hasEmpty = true;
                }
            }
            if(!hasEmpty){
                System.out.print("full");
            }
            System.out.println();
            y += -1;
        }
        sc.close();
    }
}
