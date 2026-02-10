package Class_s;

import java.util.Scanner;

class Party {
    String nameParty;
    int count;
    Scanner readName;

    // Array
    String[] name;
    String[] lastname;
    int[] constituentNumber;

    public Party(String nameParty, int count, Scanner readName) {
        this.nameParty = nameParty;
        this.count = count;
        this.readName = readName;

        this.name = new String[this.count];
        this.lastname = new String[this.count];
        this.constituentNumber = new int[this.count];

    }

    void printInfo(int number) {
        if (number < 0) {
            System.out.println("invalid region number");
        } else if (number == 0) {
            for (int i = 0; i < this.count; i++) {
                System.out.println(this.name[i] + " " + this.lastname[i] + " " + this.constituentNumber[i]);
            }
        } else {
            boolean found = false;
            for (int i = 0; i < this.count; i++) {
                if (this.constituentNumber[i] == number) {
                    System.out.println(this.name[i] + " " + this.lastname[i]);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("none");
            }
        }

    }

}

public class KorKorTor1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int count = scan.nextInt();

        Party[] party = new Party[count];
        for (int i = 0; i < count; i++) {
            String nameParty = scan.next();
            int partyMemberCount = scan.nextInt();
            party[i] = new Party(nameParty, partyMemberCount, scan);
        }

        for (int j = 0; j < party.length; j++) {
            for (int i = 0; i < party[j].count; i++) {
                party[j].name[i] = party[j].readName.next();
                party[j].lastname[i] = party[j].readName.next();
                party[j].constituentNumber[i] = party[j].readName.nextInt();
            }
        }

        final int K = scan.nextInt();
        for (int i = 0; i < K; ++i) {
            int partyNumber = scan.nextInt() - 1;
            int regionNumber = scan.nextInt();
            party[partyNumber].printInfo(regionNumber);
        }

    }
}
