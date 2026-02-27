import java.util.Scanner;

class Blade {
    // infiled
    int size;
    int number;
    int angle;
    double hp;
    boolean valid;

    // construtor
    public Blade(int size, int number, int angle, double hp) {
        this.size = size;
        this.number = number;
        this.angle = angle;
        this.hp = hp;
        valid = true;
        if (this.size >= 16 && this.size <= 24 && this.size%2 == 0) {

        } else {
            System.out.println("invalid size");
            valid = false;
        }
        if (this.number == 3 || this.number == 4 || this.number == 5) {

        } else {
            System.out.println("invalid number of blades");
            valid = false;
        }
        if (this.angle == 27 || this.angle == 30 || this.angle == 33) {

        } else {
            System.out.println("invalid angle");
            valid = false;
        }
        if (this.hp > 0) {

        } else {
            System.out.println("invalid horsepower");
            valid = false;
        }
    }

    void printInfo() {
        System.out.println(this.size + " " + this.number + " " + this.angle + " " + this.hp + " " + valid);
    }

}

public class FanCompany1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        int numb = scan.nextInt();
        int angle = scan.nextInt();
        double hp = scan.nextDouble();
        Blade ablade = new Blade(size, numb, angle, hp);
        ablade.printInfo();
    }
}
