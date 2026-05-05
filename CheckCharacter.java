import java.util.Scanner;
import java.lang.Character;

public class CheckCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int upper = 0;
        int lower = 0;
        int mix = 0;

        for (int i = 0; i < text.length(); i++) {
            char letter1 = text.charAt(i);
            if (Character.isUpperCase(letter1)) {
                upper++;
            } else if (Character.isLowerCase(letter1)) {
                lower++;
            } else {
                mix++;
            }
        }
        if (upper == text.length()) {
            System.out.println("All Capital Letter");
        } else if (lower == text.length()) {
            System.out.println("All Small Letter");
        } else {
            System.out.println("Mix");
        }
    }
}
