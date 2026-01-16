package Method;

import java.util.Scanner;

public class underrline1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count_name = sc.nextInt();
        for (int i = 0; i <count_name; i++) {
            String name = sc.next();
            System.out.println(name);
            System.out.println("--------------------");
        }
        sc.close();
    }
}
