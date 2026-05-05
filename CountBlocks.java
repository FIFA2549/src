
import java.util.Scanner;

public class CountBlocks {

    static int countFirstConsec(String str) {
        // helper method
        if (str.length() <= 1) {
            return 1;
        }
        char res = str.charAt(0);

        int first = str.indexOf(res);
        int end = str.lastIndexOf(res);
        if (str.charAt(0) == str.charAt(1)) {
            return 1 + countFirstConsec(str.substring(1));
        }
        return 1;

    }

    static int countBlocks(String str) {
        // recursion
        if (str.length() <= 1) {
            return str.length();

        }
        int first = countFirstConsec(str);
        return 1 + countBlocks(str.substring(first));

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int ans = countBlocks(str);

        System.out.println(ans);
    }
}
