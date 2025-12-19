package Array1D;

import java.util.Scanner;



public class Lease1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ct_year = sc.nextInt();
        int hi_year[] = new int[ct_year];
        for (int i = 0; i < ct_year; i++) {
            hi_year[i] = sc.nextInt();
        }
        int year = sc.nextInt();
        for (int i = 0; i < ct_year; i++) {
            if(hi_year[i] == 0){
                hi_year[i] += year-1;
            }
            else{
                hi_year[i] += year-1;
            }
        }
        for (int i = 0; i < ct_year; i++) {
            System.out.print(hi_year[i] +" ");
        }
        sc.close();
    }
}
