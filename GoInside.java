
import java.util.Scanner;

public class GoInside {

    String goInside(String str, boolean front) {
        // You can enter your code here, and only here.
        if (str.length() == 0) {
            return "";
        }
        char p1 = str.charAt(0);
        char p2 = str.charAt(str.length() - 1);
        String sub = str.substring(1, str.length() - 1);
        if (front) {
            String text = String.format("%c%c", p1, p2);
            return text + goInside(sub, false);
        } else {
            String text = String.format("%c%c", p2, p1);
            return text + goInside(sub, true);
        }

    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.next();
        GoInside gi = new GoInside();
        String answer = gi.goInside(str, true);
        System.out.println(answer);

    }
}
