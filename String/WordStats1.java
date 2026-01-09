package String;

import java.util.Scanner;

public class WordStats1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String[] text = new String[N];
        for (int i = 0; i < N; i++) {
           text[i] = sc.next(); 
        }
        int[] count_d = new int[26];
        for (int i = 0; i < N; i++) {
            char c = text[i].charAt(0);
            int idx = c - 'A';
            if (idx >= 0 && idx <26){
                count_d[idx]++;
            }
        }
        for (int i = 0; i < 26; i++) {
            if(count_d[i] > 0){
                char letter_i = (char)('A'+ i);
                System.out.println(letter_i + " " +count_d[i]);
            }
        }
        sc.close();
        
    }
}
