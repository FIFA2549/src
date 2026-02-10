package Array2D;

import java.util.Scanner;

public class WordInBracket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int pos = 0;
        while (pos < text.length()) {
            int spetifine = text.lastIndexOf("{",pos);

            if(spetifine == -1){break;}
            
            int lastSpetifine = text.indexOf("}",spetifine);

            String result = text.substring(spetifine + 1, lastSpetifine);

            pos = lastSpetifine = spetifine + 1;
            System.out.println(result);
        }
    }
}
