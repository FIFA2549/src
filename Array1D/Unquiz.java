package Array1D;

import java.util.Scanner;

public class Unquiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] Arr = new int[N];
        for (int i = 0; i < Arr.length; i++) {
            Arr[i] = sc.nextInt();
        }
        boolean Arr1[] = new boolean[N];
        for (int i = 0; i < Arr.length; i++) {
            if(Arr1[i] == true){
                continue;
            }
            for (int j = 1; j < Arr.length; j++) {
                if(Arr[i] == Arr[j]){
                    Arr1[j] = true;
                }
            }
            System.out.print(Arr[i]+" ");
        }
    }
}
