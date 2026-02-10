package Class_s;

import java.util.Scanner;

class Ethanol {
    //infiled
    int Intense;
    int Quantity;
    int Remaining;
    public Ethanol(int intense, int quantity) {
        this.Intense = intense;
        this.Quantity = quantity;
        this.Remaining = quantity;
    }
    void used(int useEthanol){
        if(this.Remaining < useEthanol){
            this.Remaining = 0;
        }
        else{
            this.Remaining = this.Remaining - useEthanol;
        }
    }
    void printInfo(){
        System.out.print("Ethanol "+ this.Intense +"% ("+this.Remaining+"ml./"+this.Quantity+"ml.)");
    }
        
}
public class Ethanol1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int intense = sc.nextInt();
        int quantity = sc.nextInt();
        int useEthanol = sc.nextInt();
        Ethanol E = new Ethanol(intense, quantity);
        E.used(useEthanol);
        E.printInfo();
        sc.close();
    }
}
