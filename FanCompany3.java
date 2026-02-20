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
        if (this.size >= 16 && this.size <= 24 && this.size != 21) {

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

class Motor {
    // infiled
    double V, I, eff;

    // constructor 1
    Motor(double V, double I, double eff) {
        this.V = V;
        this.I = I;
        this.eff = eff / 100;
    }

    // constructor 2
    Motor(double I, double eff) {
        this(220, I, eff);
    }

    double horsepower() {
        return (this.V * this.I * this.eff) / 746;
    }

    void printInfo() {
        double hp = horsepower();
        System.out.println(this.V + " " + this.I + " " + this.eff + " " + String.format("%.2f", hp));
    }
}

class ElectricFan {
    // infiled
    int productID;
    int blade;
    int motor;
    boolean status;
    int count = 0;
    Blade blade1;

    // construtor
    ElectricFan(int blade, int motor) {
        count++;
        productID = count;
        this.blade = blade;
        this.motor = motor;

        if (this.motor >= blade1.hp) {
            status = true;
        } else {
            status = false;
        }
    }

    

}

public class FanCompany3 {
    public static void main(String[] args) {

    }
}
