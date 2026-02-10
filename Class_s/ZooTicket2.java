package Class_s;

import java.util.Scanner;

class ZooTicket{
    //infiled
    String name = "";
    String[] dts = new String[3];
    int pice = 100;
    boolean extraUsed1 = false;
    boolean extra2 = false;
    boolean extraU3 = false;
    //constructor
    public ZooTicket(String name) {
        this.name = name ;
    }
    void bookRide(){
        dts[0] = "Ride";
        pice += 40;
    }
    void bookSealShow(){
        dts[1] = "Seal";
        pice += 50;
    }
    void bookTigerShow(){
        dts[2] = "Tiger";
        pice += 65;
    }
    boolean useRide(){
        
        
        if(!extraUsed1 && "Ride".equals(dts[0])){
            System.out.println("okay");
            System.out.println("true");
            extraUsed1 = true;
            return true;
        }
        System.out.println("no");
        System.out.println("false");
        return false;
    }
    boolean enterSealShow(){
        
        if(!extra2 && "Seal".equals(dts[1])){
            System.out.println("okay");
            System.out.println("true");
            extra2 = true;
            return true;
        }
        System.out.println("no");
        System.out.println("false");
        return false;
    }
    boolean enterTigerShow(){
        if(!extraU3 && "Tiger".equals(dts[2])){
            System.out.println("okay");
            System.out.println("true");
            extraU3 = true;
            return true;
        }
        System.out.println("no");
        System.out.println("false");
        return false;
    }
    void summarize(){
        System.out.println(this.name);
        for (int i = 0; i < dts.length; i++) {
            if(dts[i] == null){
                continue;
            }
            else{
                System.out.println(dts[i]);
            }
        }
        System.out.println(pice);
    }
}

public class ZooTicket2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        ZooTicket ticket = new ZooTicket(name);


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

        final int Q = sc.nextInt();
        for (int i = 0; i <Q; i++) {
            int service = sc.nextInt();
            if(service == 0){
                break;
            }
            else if(service == 1){
                ticket.useRide();
            }
            else if(service == 2){
                ticket.enterSealShow();
            }
            else if(service == 3){
                ticket.enterTigerShow();
            }
        }
        sc.close();
        
    }
}
