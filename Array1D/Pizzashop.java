package Array1D;

import java.util.Scanner;

public class Pizzashop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int shop[] = new int[N];
        int li[] = new int[3];
        for (int i = 0; i < shop.length; i++) {
            shop[i] = sc.nextInt();
        }
        for (int i = 0; i < li.length; i++) {
            li[i] = sc.nextInt();
        }
        int idx = 0;
        int sum = 0;
        while (idx < shop.length) {
            for (int i = 0; i < li.length; i++) {
                sum = 0;
                for (int j = 0; j < li[i]; j++) {
                    if (idx >= shop.length)
                        break;
                    sum += shop[idx];
                    idx++;
                }
                System.out.print(sum + " ");
                if (idx >= shop.length)
                    break;

            }
        }
    }
}
