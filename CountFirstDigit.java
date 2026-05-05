
import java.util.Scanner;

public class CountFirstDigit {

    static int countFirstDigit(String str) {
        if (str.length() == 0) {
            return 0;
        }
        char res = str.charAt(0);
        if (str.lastIndexOf(res) == 0) {
            if (Character.isDigit(res)) {
                return 1 + countFirstDigit(str.substring(1));
            }

        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int ans = countFirstDigit(str);
        System.out.println(ans);
    }
}
