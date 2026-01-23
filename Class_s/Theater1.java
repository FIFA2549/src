package Class_s;

import java.util.Scanner;
class Theater {
 // You can enter your code here and only here.
    private boolean is3D;
    private boolean isLuxury;
    private boolean[] seats;
    private String title;
    private int basePrice;
    // Constructor
     Theater(boolean is3D, boolean isLuxury, int numSeats){
        this.is3D = is3D;
        this.isLuxury = isLuxury;

        this.seats = new boolean[numSeats + 1];

     }
     // Method
     void setTitle(String title){
        // check title is null or length are 0
        if(title == null || title.length() == 0){
            System.out.println("invalid title");
        }
        else {
            // if sucees set value in member value
            this.title = title;
        }
     }

     void setBasePrice (int price){
        if(price <=  0){
            System.out.println("invalid price");
        }
        else{
            this.basePrice = price;
        }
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

        System.out.println(seats.length-1);

        if(title == null || title.length() == 0){
            System.out.println("title is not set");
        }else{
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

// Do not modify the code below. You must leave it as is.
public class Theater1 {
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
        Theater t = new Theater(threeD, luxury, numSeats);

        String dummy = scan.nextLine();// throw away a new line character
        String title = scan.nextLine();
        if(title.compareTo("-1") == 0)
            t.setTitle(null);
        else
            t.setTitle(title);

        int basePrice = scan.nextInt();
        t.setBasePrice(basePrice);
        t.printInfo();
    }
}
