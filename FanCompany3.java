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
        if (this.size >= 16 && this.size <= 24 && this.size % 2 == 0) {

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
    Blade blade;
    Motor motor;
    boolean status;
    static int count = 0;
    Blade blade1;

    // construtor
    ElectricFan(Blade blade, Motor motor) {
        count++;
        productID = count;
        this.blade = blade;
        this.motor = motor;

        if (motor.horsepower() >= blade.hp) {
            status = true;
        } else {
            status = false;
        }
    }

    boolean changeBlade(Blade blade) {
        this.blade = blade;
        if (motor.horsepower() >= blade.hp) {
            status = true;
        } else {
            status = false;
        }
        return status;
    }

    boolean changeMotor(Motor motor) {
        this.motor = motor;
        if (motor.horsepower() >= blade.hp) {
            status = true;
        } else {
            status = false;
        }
        return status;
    }

    void printInfo() {
        System.out.println(
                productID + " " + this.blade.size + " " + this.blade.hp + " "
                        + this.motor.I + " " + String.format("%.2f", this.motor.horsepower())
                        + " "
                        + status);
    }

}

public class FanCompany3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int size, numb, angle;
        double hp, v, i, eff;
        Blade ablade = null;
        Motor motor = null;
        ElectricFan eFan = null;
        for (int index = 0; index < n; index++) {
            int cmd = sc.nextInt();
            if (cmd == 0) {
                size = sc.nextInt();
                numb = sc.nextInt();
                angle = sc.nextInt();
                hp = sc.nextDouble();
                ablade = new Blade(size, numb, angle, hp);
                v = sc.nextDouble();
                i = sc.nextDouble();
                eff = sc.nextDouble();
                motor = new Motor(v, i, eff);
                eFan = new ElectricFan(ablade, motor);
            } else if (cmd == 1) {
                size = sc.nextInt();
                numb = sc.nextInt();
                angle = sc.nextInt();
                hp = sc.nextDouble();
                ablade = new Blade(size, numb, angle, hp);
                eFan.changeBlade(ablade);
            } else if (cmd == 2) {
                v = sc.nextDouble();
                i = sc.nextDouble();
                eff = sc.nextDouble();
                motor = new Motor(v, i, eff);
                eFan.changeMotor(motor);
            }
            eFan.printInfo();
        }
        sc.close();
    }
}
