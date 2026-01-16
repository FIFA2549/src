package Class_s;

import java.util.Scanner;
class Theater_t {
    private boolean is3D;
    private boolean isLuxury;
    private boolean[] seats;
    private String title;
    private int basePrice;
    
    Theater_t(boolean is3D, boolean isLuxury, int numSeats){
        this.is3D = is3D;
        this.isLuxury = isLuxury;
        this.seats = new boolean[numSeats + 1];
    }
    
    void setTitle(String title){
        if(title == null || title.length() == 0){
            System.out.println("invalid title");
        }
        else {
            this.title = title;
        }
    }

    void setBasePrice(int price){
        if(price <= 0){
            System.out.println("invalid price");
        }
        else{
            this.basePrice = price;
        }
    }
    
    int reserveOne(int seatNumber){
        if(seatNumber <= 0 || seatNumber >= seats.length){
            System.out.println("sorry");
            return -1;
        }
        
        if(seats[seatNumber] == true){
            System.out.println("sorry");
            return -1;
        }
        
        seats[seatNumber] = true;
        return calculatePrice(seatNumber);
    }
    
    int reserveMutiple(int numSeats, int seatNumber){
        if(numSeats <= 0){
            System.out.println("sorry");
            return -1;
        }
        
        if(seatNumber <= 0 || seatNumber >= seats.length){
            System.out.println("sorry");
            return -1;
        }
        
        int lastSeat = seatNumber + numSeats - 1;
        
        if(lastSeat >= seats.length){
            System.out.println("sorry");
            return -1;
        }
        
        for(int i = seatNumber; i <= lastSeat; i++){
            if(seats[i] == true){
                System.out.println("sorry");
                return -1;
            }
        }
        
        for(int i = seatNumber; i <= lastSeat; i++){
            seats[i] = true;
        }
        
        int totalPrice = 0;
        for(int i = seatNumber; i <= lastSeat; i++){
            totalPrice += calculatePrice(i);
        }
        
        return totalPrice;
    }
    
    int calculatePrice(int seatNumber){
        int price = basePrice;
        
        return price;
    }
    
    void printInfo(){
        if(is3D){
            System.out.println("3D");
        }
        else{
            System.out.println("No 3D");
        }

        if(isLuxury){
            System.out.println("Luxury");
        }
        else{
            System.out.println("Standard");
        }

        System.out.println(seats.length - 1);

        if(title == null || title.length() == 0){
            System.out.println("title is not set");
        }
        else{
            System.out.println(title);
        }
        
        if(basePrice <= 0){
            System.out.println("price is not set");
        }
        else{
            System.out.println(basePrice);
        }
    }
}

public class Theater2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int threeD1 = scan.nextInt();
        int luxury1 = scan.nextInt();
        int numSeats = scan.nextInt();
        boolean threeD = false;
        boolean luxury = false;
        if(threeD1 == 1)
            threeD = true;
        if(luxury1 == 1)
            luxury = true;
        Theater_t t = new Theater_t(threeD, luxury, numSeats);

        String dummy = scan.nextLine();
        String title = scan.nextLine();
        if(title.compareTo("-1") == 0)
            t.setTitle(null);
        else
            t.setTitle(title);

        int basePrice = scan.nextInt();
        t.setBasePrice(basePrice);
        int N = scan.nextInt();
        for (int i = 0; i < N; i++) {
            int numberOfSeats = scan.nextInt();
            int seatNumber = scan.nextInt();
            int totalPrice;
            if(numberOfSeats == 1){
                totalPrice = t.reserveOne(seatNumber);
            }
            else{
                totalPrice = t.reserveMutiple(numberOfSeats, seatNumber);
            }
            if(totalPrice > 0){
                System.out.println(totalPrice);
            }
        }
        t.printInfo();
    }
}