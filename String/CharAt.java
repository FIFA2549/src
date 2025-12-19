package String;

import java.util.Scanner;

public class CharAt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int num = sc.nextInt();
        if (num <= 0 || num > str.length()){
            System.out.print("invalid position");
        }
        else{
            System.out.print(str.charAt(num-1));
        }
        sc.close();
    }
}
