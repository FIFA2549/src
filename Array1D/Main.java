package Array1D;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();      // รับจำนวนข้อมูล
        int[] check = new int[201];

        for (int i = 0; i < n; i++) {   // for เดียว
            int x = sc.nextInt();       // รับค่าทีละตัว
            int index = x + 100;        // บวก 100
            if (check[index] == 0) {
                System.out.print(x + " ");
                check[index] = 1;
            }
        }
    }
}