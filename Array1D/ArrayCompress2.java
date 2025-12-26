package Array1D;

import java.util.Scanner;

public class ArrayCompress2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Arr[] = new int[N];
        int k1[] = new int[3];
        int sum = 0;
        for (int i = 0; i < N; i++) {
            Arr[i] = sc.nextInt();
        }
        for (int i = 0; i <3; i++) {
            k1[i] = sc.nextInt();
        }
        int count = 0;
        int temp = 0;
        for (int i = 0; i < Arr.length; i++) {
            int count2 = 0;
            for (int j = 0; j < k1.length; j++) {
                if (Arr[i] == k1[j]){
                    count2++;
                }
            }
            
            if(count2 != 0){
                count++;
                System.out.print(+sum+" ");
                sum = 0;
            }
            else{
                sum+=Arr[i];
                count = 0;
            }
            if(count == 1){
                temp = Arr[i];
            }
            
        }
    }
}
