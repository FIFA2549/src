import java.util.Scanner;

class House {
    // inflied
    int width;
    int length;
    int countHouse;
    String name;
    int cnt_pig = 0;
    int area;

    // overloaded Constructor
    public House(int width, int length, int countHouse, String name) {
        this.width = width;
        this.length = length;
        this.countHouse = countHouse;
        this.name = name;
        this.area = length * width;
        System.out.println(
                this.name + ", Width " + this.width + ", Length " + this.length + ", Piggies " + this.countHouse);
    }

    void printPiggies() {
        int Used = this.countHouse * 9;
        int left = this.area - Used;
        System.out.println(this.name + ", Piggies " + this.countHouse + ", Used " + Used + ", Left " + left);
    }

    static void encourage() {
        System.out.println("Piggy Together STRONG!");
    }

    boolean addPiggies(int K) {
        if (9 * (this.countHouse + K) <= this.area) {
            this.countHouse += K;
            return true;
        } else {
            return false;
        }
    }

    int removePiggies(int R) {
        int removed;
        if (R > this.countHouse) {
            removed = this.countHouse;
            this.countHouse = 0;
        } else {
            removed = R;
            this.countHouse -= R;
        }
        return removed;
    }
}

public class PiggyHouse2 {
    public static void main(String[] args) {
        /* call encourage */
        House.encourage();
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        /* Define an array of House */
        House[] house = new House[N];
        for (int i = 0; i < N; i++) {
            /*
             * Create an object
             * Put the object into the array at .. position
             */
            int width = sc.nextInt();
            int length = sc.nextInt();
            int countHouse = sc.nextInt();
            String name = sc.next();

            house[i] = new House(width, length, countHouse, name);
        }
        while (true) {
            int C = sc.nextInt();
            if (C == 0) {
                break;
            }
            if (C == 1) {
                int M = sc.nextInt() - 1;
                house[M].printPiggies();
                ;
            }
            if (C == 2) {
                int M = sc.nextInt() - 1;
                int K = sc.nextInt();

                if (house[M].addPiggies(K)) {
                    house[M].printPiggies();
                } else {
                    System.out.println("Sorry");
                }
            }
            if (C == 3) {
                int M = sc.nextInt() - 1;
                int R = sc.nextInt();
                int removed = house[M].removePiggies(R);
                System.out.println("remove " + removed + " from " + house[M].name);
            } 
            if (C == 4) {

                int M = sc.nextInt() - 1;
                int J = sc.nextInt() - 1;
                int K = sc.nextInt();

                int removed = house[M].removePiggies(K);

                if (removed == 0) {
                    System.out.println("Unsuccessful");
                    continue;
                }

                if (house[J].addPiggies(removed)) {

                    System.out.println(
                            "move " + removed +
                                    " piggies from " +
                                    house[M].name +
                                    " to " +
                                    house[J].name);

                } else {

                    house[M].addPiggies(removed); // rollback
                    System.out.println("Unsuccessful");
                }
            }

        }
    }
}
