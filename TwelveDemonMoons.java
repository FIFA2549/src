import java.util.ArrayList;
import java.util.Scanner;

class Demons {

    private String name;
    private int Hp;
    private String Background;

    public Demons(String name, int Hp, String Background) {
        this.name = name;
        this.Hp = Hp;
        this.Background = Background;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return Hp;
    }

    public String getBackground() {
        return Background;
    }

    public void setHp(int Hp) {
        this.Hp = Hp;
    }

}

class Muzan extends Demons {

    // infiled private
    private String Alias;
    private String Gender;
    private int blood;

    // infiled public
    public int power;

    Muzan(String name, int[] Hp, String Background, int form) {
        super(name, Hp[form] / 2, Background);
        if (form == 0) {
            Alias = "Child";
            Gender = "Male";
        } else if (form == 1) {
            Alias = "Geisha";
            Gender = "Female";
        } else if (form == 2) {
            Alias = "The King of Demons";
            Gender = "Male";
        }
        blood = Hp[form] / 2;

        power = (blood + (Hp[form] / 2)) * 50;
    }

    Muzan(String name) {
        super(name, 0, "Unknown");
    }

    int Blood() {
        int blood1 = (blood * 10) / 100;
        if (blood > blood1) {
            blood -= blood1;
            power =( blood + (getHp())) * 50;
            return blood1;
        }
        return 0;
    }

    void printInfo() {
        String text = String.format("%s ( %s )\nGender : %s\nHP : %d\nBlood : %d\nPower : %d \nBackground : %s",
                getName(),
                Alias, Gender, getHp(), blood, power, getBackground());
        System.out.println(text);
    }

}

class DemonMoons_UpperRanks extends Muzan {
    public int rank;

    DemonMoons_UpperRanks(String name, int rank, int blood) {
        super(name);
        this.rank = rank;
        super.power = rank * (blood * 50);
        setHp(rank * blood * 75);
    }

    void Blood(int blood) {
        super.power += blood * 50;
        setHp(getHp() + blood * 75);
    }

    @Override
    void printInfo() {
        System.out.println("Name : " + getName());
        System.out.println("Upper Rank : " + rank);
        System.out.println("Power : " + super.power);
        System.out.println("HP : " + getHp());
        System.out.println("Background : " + getBackground());
    }
}

class DemonMoons_LowerRanks extends Muzan {
    public int rank;

    DemonMoons_LowerRanks(String name, int rank, int blood) {
        super(name);
        this.rank = rank;
        super.power = rank * (blood * 25);
        setHp(rank * blood * 50);
    }

    void Blood(int blood) {
        super.power += blood * 25;
        setHp(getHp() + blood * 50);
    }

    @Override
    void printInfo() {
        System.out.println("Name : " + getName());
        System.out.println("Lower Ranks : " + rank);
        System.out.println("Power : " + super.power);
        System.out.println("HP : " + getHp());
        System.out.println("Background : " + getBackground());
    }
}

public class TwelveDemonMoons {

    private static ArrayList<Muzan> DemonMoons = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int hp[] = new int[3];
        for (int i = 0; i < 3; i++) {
            hp[i] = sc.nextInt();
        }
        String t = sc.nextLine();
        String bg = sc.nextLine();
        int type = sc.nextInt();
        Muzan muzun = new Muzan(name, hp, bg, type);
        for (;;) {
            int type_demon = sc.nextInt();
            if (type_demon == 0) {
                break;
            } else if (type_demon > 0) {
                String n = sc.next();
                int rank = sc.nextInt();
                int blood = muzun.Blood();
                Muzan upper = new DemonMoons_UpperRanks(n, rank, blood);
                DemonMoons.add(upper);

            } else {
                String n = sc.next();
                int rank = sc.nextInt();
                int blood = muzun.Blood();
                Muzan lower = new DemonMoons_LowerRanks(n, rank, blood);
                DemonMoons.add(lower);
            }
        }

        int com = sc.nextInt();
        for (int i = 0; i < com; i++) {
            int id = sc.nextInt() - 1;
            int blood = muzun.Blood();
            if (DemonMoons.get(id) instanceof DemonMoons_UpperRanks) {
                DemonMoons_UpperRanks up = (DemonMoons_UpperRanks) DemonMoons.get(id);
                up.Blood(blood);
                DemonMoons.set(id, up);

            } else if (DemonMoons.get(id) instanceof DemonMoons_LowerRanks) {
                DemonMoons_LowerRanks low = (DemonMoons_LowerRanks) DemonMoons.get(id);
                low.Blood(blood);
                DemonMoons.set(id, low);

            }
        }
        muzun.printInfo();
        for (Muzan x : DemonMoons) {
            if (x instanceof DemonMoons_UpperRanks) {
                DemonMoons_UpperRanks up = (DemonMoons_UpperRanks) x;
                up.printInfo();
            } else if (x instanceof DemonMoons_LowerRanks) {
                DemonMoons_LowerRanks low = (DemonMoons_LowerRanks) x;
                low.printInfo();
            }
        }

    }
}