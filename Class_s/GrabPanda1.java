// package Class_s;

// import java.util.Scanner;

// class FoodOrder {
//     // infiled
//     String name = "";
//     int foodTotal = 0;
//     //construtor
//     public FoodOrder(String name){
//         this.name = name;
//     }
//     void addFood(int price){
//         foodTotal += price;
//     }
//     void finalzeReceipt(){
//         int ship = 0;
//         if(foodTotal <= 50){
//             ship = 20;
//         }
//         else if(foodTotal > 50 && foodTotal <= 150){
//             ship = 10;
//         }
//         else{
//             ship = 0;
//         }
//         System.out.println(name);
//         System.out.println(foodTotal);
//         System.out.println(ship);
//         System.out.println(foodTotal+ship);
//     }
// }

// public class GrabPanda1 {
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         String name = scan.next();
//         int N = scan.nextInt();

//         FoodOrder order = new FoodOrder(name);
//         for(int i = 0; i < N; ++i) {
//             int price = scan.nextInt();
//             order.addFood(price);
//         }
//         order.finalzeReceipt();
//         scan.close();
//     }
// }
