package Array1D;

import java.util.Scanner;

public class ArrayCompress1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Arr[] = new int[N];
        int sum = 0;
        for (int i = 0; i < N; i++) {
            Arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int temp = 0;
        for (int i = 0; i < Arr.length; i++) {
            if (Arr[i] != k){
                 sum+=Arr[i];
            }
            if (i == Arr.length-1){
                System.out.print(sum);
            }
            if(Arr[i] == k){
                System.out.print(sum +" "+k+" ");
                sum = 0;
            }
        }
    }
}