// package Class_s;

// import java.util.Scanner;

// class House {
//     int width;
//     int length;
//     int CountHouse;
//     int cnt_pig = 0;

//     public House(int width, int length) {
//         this.width = width;
//         this.length = length;
//     }

//     void printPiggies() {
//         System.out.println("Piggies " + cnt_pig + ", Space " + cnt_pig * 9);
//     }

//     static void encourage() {
//         System.out.println("Piggy Together STRONG!");
//     }
// }

// public class PiggyHouse {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int w = sc.nextInt();
//         int l = sc.nextInt();
//         House H = new House(w, l);
//         H.encourage();
//         while (true) {
//             int K = sc.nextInt();
//             if ((K+H.cnt_pig) * 9 <= w*l) {
//                 H.cnt_pig += K;
//                 H.printPiggies();
//             } else {
//                 System.out.println("no space, need a new house");
//                 break;
//             }
//         }
//     }
// }
