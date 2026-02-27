// package Class_s;


// import java.util.Scanner;

// import House;

// class House {
//     // infiled
//     int landSize;
//     int quality;
//     int floors;
//     int houseArea;

//     int price;

//     public House(int landSize, int quality, int floors, int houseArea) {
//         this.landSize = landSize;
//         this.quality = quality;
//         this.floors = floors;
//         this.houseArea = houseArea;
//         this.price = computePrice(landSize, quality, floors, houseArea);
//     }

//     int computePrice(int landsize, int quality, int floors, int houseArea) {
//         int land = 10000 * this.landSize;
//         int total = 0;
//         int quality1 = 0;
//         if (this.floors > 1) {
//             total = 200000 * (this.floors - 1);
//         }
//         if (this.quality == 1) {
//             quality1 = 10000 * (this.houseArea);
//         } else if (this.quality == 2) {
//             quality1 = 8000 * (this.houseArea);
//         } else if (this.quality == 3) {
//             quality1 = 5000 * (this.houseArea);
//         }
//         return land + total + quality1;
//     }
// }

// public class HousePrice1 {
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         int landSize = scan.nextInt();
//         int quality = scan.nextInt();
//         int floors = scan.nextInt();
//         int houseArea = scan.nextInt();

//         House house = new House(landSize, quality, floors, houseArea);
//         System.out.println(house.landSize + " " +
//                 house.quality + " " + house.floors + " " +
//                 house.houseArea);
//         System.out.println(house.price);
//     }
// }
