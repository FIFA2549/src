package String;

import java.util.Scanner;

public class charcount2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int K  =sc.nextInt();
        int Arr[] = new int[101];
        int count = 0;
        while (true){
            String t = sc.nextLine();
            count++;
            int t_cnt = t.length();
            for (int i = 0; i < t_cnt; i++) {
                int index = t.charAt(i);
                Arr[index] += 1;
                for (int j = 0; j < Arr.length; j++) {
                    if(Arr[j] == K){
                        System.out.println((char)j);
                        System.out.print(count-1);
                        System.exit(0);
                    }
                }
            }
        }
    }
}
