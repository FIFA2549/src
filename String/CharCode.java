package String;

import java.util.Scanner;

public class CharCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String code = sc.next();
        int valcode = (int) code.charAt(0);
        System.out.print(valcode);
        sc.close();
    }
}
