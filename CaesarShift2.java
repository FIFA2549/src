import java.util.Scanner;

public class CaesarShift2 {
    String cshift2(String msg, int[] dist, int i) {
        // You can enter your code here and only here.
        if (msg.length() <= 0) {
            return msg;
        }

        char res = msg.charAt(0);
        int step = dist[i % dist.length];

        char ch = (char) (res + step);

        if (ch > 'Z') {
            char p = (char) (ch - 'Z');
            ch = (char) ('A' + p - 1);
        }
        return ch + cshift2(msg.substring(1), dist, i + 1);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String msg = scan.next();
        int n = scan.nextInt();
        int[] dist = new int[n];
        for (int i = 0; i < n; ++i)
            dist[i] = scan.nextInt();
        CaesarShift2 cs = new CaesarShift2();
        String ans = cs.cshift2(msg, dist, 0);
        System.out.println(ans);
    }
}
