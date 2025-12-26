package String;

import java.util.Scanner;

public class charcount1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int s_count = s.length();
        // System.out.print(s_count);
        int[] Arr = new int[101];
        for (int i = 0; i < s_count ; i++) {
            int index = s.charAt(i);
            Arr[index] += 1;
        }
        for (int i = 0; i < Arr.length; i++) {
            if(Arr[i]> 0){
                System.out.println((char)i+" "+Arr[i]);
            }
        }
        sc.close();
    }
}
