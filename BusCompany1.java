// import java.util.Scanner;

// class Bus {
//     // infiled
//     String id;
//     int type;
//     private int seat = 0;
//     private int temp = 0;
//     private boolean active;

//     // constrctor
//     private Bus(String id, int type, int seat) {
//         this.id = id;
//         this.type = type;
//         this.seat = seat;
//         this.active = true;
//     }

//     private void printStats() {
//         System.out.println(this.id);
//         if (this.type == 1) {
//             System.out.println("Fan");
//         } else if (this.type == 2) {
//             System.out.println("P1");
//         } else {
//             System.out.println("VIP");
//         }
//         System.out.println(temp + " " + this.seat);

//         if (!active) {
//             System.out.println("Inactive");
//         }

//         if (active) {
//             System.out.println("Active");
//         }
//     }

//     private boolean reserve(int k) {
//         if (k <= 0) {
//             return false;
//         }

//         if (!active) {
//             return false;
//         }

//         if (this.seat - temp < k) {
//             return false;
//         }
//         temp += k;
//         return true;
//     }

//     private void sendToRepair() {
//         active = false;
//     }

//     private void backToService() {
//         active = true;
//     }
// }

// public class BusCompany1 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         Bus[] bus = new Bus[n];

//         for (int i = 0; i < bus.length; i++) {
//             String id = sc.next();
//             int type = sc.nextInt();
//             int seats = sc.nextInt();

//             bus[i] = new Bus(id,type,seats);
//         }
//     }
// }
