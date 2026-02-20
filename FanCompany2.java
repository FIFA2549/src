import java.util.Scanner;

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

public class FanCompany2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v = sc.nextDouble();
        double i = sc.nextDouble();
        double eff = sc.nextDouble();
        Motor motor = null;
        if (v == 220) {
            motor = new Motor(i, eff);
        } else {
            motor = new Motor(v, i, eff);
        }
        motor.printInfo();
    }
}
