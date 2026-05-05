import java.util.Scanner;

public class CharSelector {

    String selectChar(String s, int[] k) {
        // Enter your code here and only here
        if (s.length() == 1) {
            return s;
        }
        int step = k[s.length() - 1];
        int index = s.length() - 1;
        int newIndex = index - step;

        while (newIndex < 0) {
            newIndex += s.length();
        }
        char res = s.charAt(newIndex);

        String text = s.substring(0, s.length() - 1);

        return selectChar(text, k) + res;

    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();
        final int N = s.length();
        int[] k = new int[N];
        for (int i = 0; i < N; ++i) {
            k[i] = scan.nextInt();
        }
        CharSelector selector = new CharSelector();
        String ans = selector.selectChar(s, k);
        System.out.println(ans);
        scan.close();
    }
}
