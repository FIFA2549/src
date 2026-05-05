import java.util.Scanner;

public class RemoveAnyDup {
    String removeAnyDup(String str) {
        if (str.length() == 1) {
            return str;
        }
        char res = str.charAt(str.length() - 1);
        // res เป็นตัวสุดท้ายของ string

        // do your duplicate logic here
        // hint: use indexOf
        String text = str.substring(0, str.length() - 1);

        // use if/else to return
        if (text.indexOf(res) != -1) {
            return removeAnyDup(text);
        } else {
            return removeAnyDup(text) + res;
        }

    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.next();
        RemoveAnyDup remover = new RemoveAnyDup();
        String result = remover.removeAnyDup(str);
        System.out.print(result);

    }
}
