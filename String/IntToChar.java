package String;

import java.util.Scanner;

public class IntToChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        if (code >= 65 && code <= 90){
            System.out.print((char) code);
        }
        else{
            System.out.print("unsupported code");
        }
        sc.close();
    }
}
