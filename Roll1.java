import java.util.Scanner;

class Roll {
    // infiled
    int Primogem = 0;
    int RollPulled = 0;
    int RollLeftFromPrimogem = 0;
    int RemainRoll = 0;
    double Chance = 0.6;

    public Roll() {
        this.Chance = Chance;
    } 

    static void RoolPrint() {
        System.out.println("How many roll you pulled? : ");
    }

    static void PrimogemPrint() {
        System.out.println("How many Primogem you have left? : ");
    }

    static void GotFiveStarPrint() {
        System.out.println("Did you get 5★ Character or not? (1 if yes, 0 if no): ");
    }

    int processRP(int primogem) {
        return primogem / 160;
    }

    int processRR(int roll) {
        if (90 - roll < 0) {
            return 0;
        }
        return 90 - roll;
    }

    double CalculateChance(int roll) {
        if (roll < 74) {
            Chance = 0.6;
            return Chance;
        } else if (roll >= 74 && roll < 90) {
            Chance = 0.6 + (roll - 73) * 6;
            if (Chance >= 100) {
                Chance = 100;
                return Chance;
            } else {
                return Chance;
            }
        } else {
            Chance = 100;
            return Chance;
        }
    }
}

public class Roll1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Roll.RoolPrint();
        int roll = sc.nextInt();
        Roll.PrimogemPrint();
        int primogem = sc.nextInt();

        Roll R = new Roll();
        Roll.GotFiveStarPrint();
        int Got = sc.nextInt();
        if (Got == 1) {
            System.out.println("Did you get the feature character? (1 if yes, 0 if no): ");
            int GotFeature = sc.nextInt();
            if (GotFeature == 0) {
                System.out.println("You lost 50/50. Next 5★ will guarantee Feature Character.");
            } else {
                System.out.println("Next time if 5★ appear, you have 50% chance it will be the Feature Character.");
            }
        } else {
            System.out.println("You have " + R.CalculateChance(roll) + " % in getting 5★ Character");
            System.out.println("You will need to pull for " + R.processRR(roll) + " roll. It will guarantee getting 5★");
            System.out.println("and from your Primogem left, you can only pull for " + R.processRP(primogem) + " roll");
        }
    }
}