package Method;

import java.util.Scanner;

public class UnderLine_With_parameter {
    public static void line(int line_name) {
        for (int i = 0; i < line_name; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count_name = sc.nextInt();
        for (int i = 0; i <count_name; i++) {
                String name = sc.next();
                int line_name = sc.nextInt();
                System.out.println(name);
                line(line_name);
        }
        sc.close();
   }
}
