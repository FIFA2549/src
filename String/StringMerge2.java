package String;

import java.util.Scanner;

public class StringMerge2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read input String
        String text1 = sc.next();
        String text2 = sc.next();

        int min = Math.min(text1.length(), text2.length());
        for (int i = 0; i < min; i++) {
            char letter1 = text1.charAt(i);
            char letter2 = text2.charAt(i);

            //Upper vs Lower -> Upper
            if(Character.isUpperCase(letter1) && Character.isLowerCase(letter2)) {
                System.out.print(letter1);
            }
            else if(Character.isUpperCase(letter2) && Character.isLowerCase(letter1)) {
                System.out.print(letter2);
            }
            // Digit vs Letter -> Digit
            else if(Character.isDigit(letter1) && Character.isLetter(letter2)){
                System.out.print(letter1);
            }
            else if(Character.isDigit(letter2) && Character.isLetter(letter1)){
                System.out.print(letter2);
            }
            // Breacket vs Letter -> Bracket
            else if(isBracket(letter1) && Character.isLetter(letter2)){
                System.out.print(letter1);
            }
            else if(isBracket(letter2) && Character.isLetter(letter1)){
                System.out.print(letter2);
            }
            // Brecket vs Digit -> Bracket
            else if (isBracket(letter1) && Character.isDigit(letter2)){
                System.out.print(letter1);
            }
            else if (isBracket(letter2) && Character.isDigit(letter1)){
                System.out.print(letter2);
            }
            else{
                System.out.print(letter1);
            }
            sc.close();
        }
    }
    public static boolean isBracket(char c) {
        return c == '(' || c == ')' || c == '[' || c == ']' ||
        c == '{' || c == '}';
    }
}
