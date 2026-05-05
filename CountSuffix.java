
import java.util.Scanner;

public class CountSuffix {

    static int countsuffix(String str, char c) {
        //recursion
        if (str.length() == 0) {
            return 0;
        }

        char res = str.charAt(str.length() - 1);
        if (res == c) {
            return countsuffix(str.substring(0, str.length() - 1), c) + 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        char c = sc.next().charAt(0);
        int ans = countsuffix(str, c);
        System.out.println(ans);
    }
}
