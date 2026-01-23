package Class_s;

import java.util.Scanner;

class Food {
    // filed
    String FoodName;
    String[] Content1 = new String[3];
    int[] weight = new int[3];

    int count = 0;

    public Food(String FoodName, String content1, int fristweight) {
        this.FoodName = FoodName;
        Content1[0] = content1;
        weight[0] = fristweight;
        count = 1;
    }

    void addContent(String content1, int w1) {
        if (count < 3) {
            Content1[count] = content1;
            weight[count] = w1;
            count++;
        }
    }

    void printInfo() {
       int totalWeight = 0;
        for (int i = 0; i < count; i++) {
            totalWeight += weight[i];
        }

        System.out.println(FoodName);
        System.out.println(totalWeight);
        for (int i = 0; i < count; i++) {
            System.out.print(Content1[i]);
            if (i < count - 1) System.out.print(" ");
        }
        System.out.println();
    }

}

public class FoodContent1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String foodName = scan.next();
        String content1 = scan.next();
        int w1 = scan.nextInt();

        // สร้างวัตถุ Food ตรงนี้ ฮวงจุ้ยดี ชีวิตจะง่าย
        Food f = new Food(foodName, content1, w1);
        int q = scan.nextInt();

        while (q != 0) {

            if (q == 1) {
                f.printInfo();
            } else if (q == 2) {
                String name = scan.next();
                int w = scan.nextInt();
                f.addContent(name, w);
                q = scan.nextInt();
            }
        }
    }
}
