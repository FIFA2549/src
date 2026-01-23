import java.util.Scanner;

public class SecondLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = a/10;
        System.out.printf("%d",b%10);
    }
}
