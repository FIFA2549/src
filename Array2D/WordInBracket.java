package Array2D;

import java.util.Scanner;

public class WordInBracket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        boolean found = false;
        int pos = 0;

        while (true) {
            int close = text.indexOf("}", pos);
            if (close == -1) break;

            int open = text.lastIndexOf("{", close);
            if (open == -1) {
                pos = close + 1;
                continue;
            }

            String word = text.substring(open + 1, close);

            if (!word.contains("{") && !word.contains("}") && !word.isEmpty()) {
                System.out.println(word);
                found = true;
            }

            pos = close + 1;
        }

        if (!found) {
            System.out.println("not found");
        }
    }
}
