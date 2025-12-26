package Array1D;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int[] k = new int[3];
        for (int i = 0; i < k.length; i++) {
            k[i] = sc.nextInt();
        }

        int sum = 0;
        int first = -1;
        int countK = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean isK = false;
            for (int j = 0; j < k.length; j++) {
                if (arr[i] == k[j]) {
                    isK = true;
                    break;
                }
            }

            if (isK) {
                countK++;
                if (countK == 1) {
                    first = arr[i];
                    System.out.println(sum);
                }
                sum = 0;
            } else {
                // System.out.print( arr[i] + " ");
                sum += arr[i];
                countK = 0;
            }
        }
    }
}
