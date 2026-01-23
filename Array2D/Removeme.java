package Array2D;

import java.util.Scanner;

public class Removeme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            int direction = sc.nextInt();
            String opscel = sc.next();

            int idx;
            if(direction == 1){
                idx = text.indexOf(opscel);
            }
            else{
                idx = text.lastIndexOf(opscel);
            }

            if (idx == -1){
                System.out.println(text);
                continue;
            }
            String front = text.substring(0,idx);
            String back = text.substring(idx + opscel.length());

            text = front+back;
            System.out.println(text);
        }

    }
}
