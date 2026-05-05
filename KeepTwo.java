import java.util.Scanner;

public class KeepTwo {
    String keepTwo(String str) {
        if (str.length() == 1) {
            return str;
        }
        char res = str.charAt(str.length() - 1);

        String text = str.substring(0, str.length() - 1);


        if (text.indexOf(res) == text.lastIndexOf(res)) {
            return keepTwo(text) + res;
        } else {
            return keepTwo(text);
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.next();
        KeepTwo kt = new KeepTwo();
        String answer = kt.keepTwo(str);
        System.out.print(answer);

    }
}
