
import java.util.Scanner;

public class MaxConsec {

    static int countFirstConsec(String str) {
        // เขียน recursion เพื่อหาจำนวนตัวอักษรตัวแรกที่ซ้ำติดกัน
        if (str.length() <= 1) {
            return str.length();
        }
        if (str.charAt(0) == str.charAt(1)) {
            return 1 + countFirstConsec(str.substring(1));
        }
        return 1;
    }

    static int maxConsec(String str) {
        // เขียน recursion เพื่อหาจำนวนตัวอักษรที่ซ้ำติดกันมากที่สุด
        if (str.length() == 0) {
            return 0;
        }

        int first = countFirstConsec(str);
        int end = maxConsec(str.substring(first));

        return Math.max(first, end);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int ans = maxConsec(str);
        System.out.println(ans);
    }
}
