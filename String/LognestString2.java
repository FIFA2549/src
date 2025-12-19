package String;

import java.util.Scanner;

public class LognestString2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str_keep = "";
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < 5; i++) {
            String str = sc.nextLine();
            if(str.length() > max){
                max = str.length();
                str_keep = str;
            }
        }
        System.out.print(str_keep);
        sc.close();
    }
}
