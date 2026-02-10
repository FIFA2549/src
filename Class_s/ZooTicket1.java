package Class_s;

import java.util.Scanner;

// class ZooTicket{
//     //infiled
//     String name = "";
//     String[] dts = new String[3];
//     int pice = 100;
//     //constructor
//     public ZooTicket(String name) {
//         this.name = name ;
//     }
//     void bookRide(){
//         dts[0] = "Ride";
//         pice += 40;
//     }
//     void bookSealShow(){
//         dts[1] = "Seal";
//         pice += 50;
//     }
//     void bookTigerShow(){
//         dts[2] = "Tiger";
//         pice += 65;
//     }
//     void summarize(){
//         System.out.println(this.name);
//         for (int i = 0; i < dts.length; i++) {
//             if(dts[i] == null){
//                 continue;
//             }
//             else{
//                 System.out.println(dts[i]);
//             }
//         }
//         System.out.println(pice);
//     }
// }

public class ZooTicket1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        ZooTicket1 ticket = new ZooTicket(name);


        while (true) {
            int service = sc.nextInt();
            if(service == 0){
                break;
            }
            else if(service == 1){
                ticket.bookRide();
            }
            else if(service == 2){
                ticket.bookSealShow();
            }
            else if(service == 3){
                ticket.bookTigerShow();
            }
        }
        ticket.summarize();
        sc.close();
        
    }
}
