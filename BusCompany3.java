import java.lang.reflect.Constructor;
import java.util.Scanner;

class Bus {
    // infiled
    String id;
    int type;
    private int seat = 0;
    private int temp = 0;
    private boolean active;

    // constrctor
    Bus(String id, int type, int seat) {
        this.id = id;
        this.type = type;
        this.seat = seat;
        this.active = true;
    }

    void printStats() {
        System.out.println(this.id);
        if (this.type == 1) {
            System.out.println("Fan");
        } else if (this.type == 2) {
            System.out.println("P1");
        } else {
            System.out.println("VIP");
        }
        System.out.println(temp + " " + this.seat);

        if (!active) {
            System.out.println("Inactive");
        }

        if (active) {
            System.out.println("Active");
        }
    }

    boolean reserve(int k) {
        if (k <= 0) {
            return false;
        }

        if (!active) {
            return false;
        }

        if (seat - temp < k) {
            return false;
        }
        temp += k;
        return true;
    }

    void sendToRepair() {
        active = false;
    }

    void backToService() {
        active = true;
    }
}

public class BusCompany3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Bus[] bus = new Bus[n];

        for (int i = 0; i < n; i++) {
            String id = sc.next();
            int type = sc.nextInt();
            int seats = sc.nextInt();

            bus[i] = new Bus(id, type, seats);
        }
        int cmd = sc.nextInt();

        for (int i = 0; i < cmd; i++) {
            int P = sc.nextInt();
            int K = sc.nextInt();
            int T = sc.nextInt();

            if (P == 1) {

                boolean success = false;

                for (int j = 0; j < n; j++) {

                    if (bus[j].type == T) {

                        if (bus[j].reserve(K)) {

                            System.out.println(bus[j].id);

                            success = true;

                            break;

                        }

                    }

                }

                if (!success)
                    System.out.println("sorry");

            } else if (P == 2) {
                if (T >= 1 && T <= n) {
                    bus[T - 1].sendToRepair();
                }
            } else if (P == 3) {
                if (T >= 1 && T <= n) {
                    bus[T - 1].backToService();
                }
            }
        }
    }
}
