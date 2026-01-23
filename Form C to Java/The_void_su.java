import java.util.Scanner;

public class The_void_su {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int sl1 = 0;
        int sl2 = 0;
        for (int i = 1; i <= N; i++) {
            int sex = sc.nextInt();
            int score1 = sc.nextInt();
            int score2 = sc.nextInt();

            boolean want1 = (score1 >= 9);
            boolean want2 = (score2 >= 9);

            if (want1 && want2) {
                if (sl1 < K && sl2 < K) {
                    if (sex == 1) {
                        sl1++;
                        System.out.println(i + " " + 1);
                    } else {
                        sl2++;
                        System.out.println(i + " " + 2);
                    }
                } else if (sl1 < K) {
                    sl1++;
                    System.out.println(i + " " + 1);
                } else if (sl2 < K) {
                    sl2++;
                    System.out.println(i + " " + 2);
                }
            } else if (want1) {
                if (sl1 < K) {
                    sl1++;
                    System.out.println(i + " " + 1);
                }
            } else if (want2) {
                if (sl2 < K) {
                    sl2++;
                    System.out.println(i + " " + 2);
                }
            }
        }
        sc.close();
    }
}
