import java.util.Scanner;

public class how_to_break {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (true) {
            int a = sc.nextInt();
            if (a == 0) {
                break;
            }
            count++;
        }
        System.out.printf("%d", count);
    }
}
