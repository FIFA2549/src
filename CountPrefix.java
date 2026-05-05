
import java.util.Scanner;

public class CountPrefix {

    static int countPrefix(String str, char c) {
        // เขียน recursion
        if (str.length() == 0) {
            return 0;
        }
        char res = str.charAt(0);
        if (res == c) {
            return 1 + countPrefix(str.substring(1), c);
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        char c = sc.next().charAt(0);
        int ans = countPrefix(str, c);
        System.out.println(ans);
    }
}
