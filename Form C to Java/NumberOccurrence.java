import java.util.Scanner;

public class NumberOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int Arr[] = new int[num];
        int count = 0;
        for (int i = 0; i < num; i++) {
            Arr[i] = sc.nextInt();
        }
        int scl = sc.nextInt();
        for (int i = 0; i < num; i++) {
            if (Arr[i] == scl) {
                count++;
                System.out.printf("%d ", i + 1);
            }
        }
        if (count == 0) {
            System.out.printf("0");
        }
        sc.close();
    }
}
