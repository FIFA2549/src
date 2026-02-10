package Method;

import java.util.Scanner;

class WaterTank {
    // filed
    int W;
    int L;
    int H;
    int capacity;
    int volum;

    public WaterTank(int W, int L, int H) {
        this.W = W;
        this.L = L;
        this.H = H;
        this.capacity = W * L * H;
        this.volum = 0;
    }

    int fill(int amount){
            if(this.volum+amount > this.capacity){
                return -1;
            }
            else{
                this.volum += amount;
                return this.volum;
            }         
    }
}

public class TankObserver {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in); 
        int width = scan.nextInt(); 
        int length = scan.nextInt(); 
        int height = scan.nextInt(); 
        WaterTank tank = new WaterTank(width, length, height); 
        for(int i = 0; i < 5; ++i) { 
                int amount = scan.nextInt(); 
                int save = tank.fill(amount);
                if(save == -1){
                    System.out.println("Cannot fill the tank");
                    System.out.println(save);
                }
                else{
                    System.out.println(save); 
                }
        }
        scan.close();
    }
}
