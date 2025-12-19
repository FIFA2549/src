package String;

import java.util.Scanner;

public class LongestString4 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str_keep = "";
        int max = Integer.MIN_VALUE;
        while (true) {
            String str = sc.nextLine();
            if(str.length() >= max){
                max = str.length();
                str_keep = str;
            }
            if(str.length() == 0){
                break;
            }
        }
        System.out.print(str_keep);
        sc.close();
    }
}
