package Game;

import java.util.Scanner;

class Hero {
    String name;
    int hp;
    int typeattack;
    int attack;
    int defphysical;
    int defw;
    String type = "";

    public Hero(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        if (hp < 0 || attack < 0 || defphysical < 0 || defw < 0) {
            System.out.println("warning: value cannot be negative");
        }
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        if (typeattack == 1) {
            type = String.format("%d (physical)", this.attack);
        }
        if (typeattack == 2) {
            type = String.format("%d (magical)", this.attack);
        }
        this.defphysical = defphysical;
        this.defw = defw;
    }

    boolean checKAndWarn() {
        if (hp < 0 || this.attack < 0 || defphysical < 0 || defw < 0) {
            System.out.println("warning: value cannot be negative");
            System.out.println("warning: value cannot be negative");
            return false;
        }
        return true;
    }

    void printInfo() {
        String text = String.format("Name: %s\nHP: %d\nAttack: %s \nDefense: %d (physical), %d (magical)", this.name,
                this.hp, type, this.defphysical, this.defw);
        System.out.println(text);
    }

}

class Team {
    Hero[] members;

    public Team(Hero[] hero) {
        if (!is5MemberTeam(hero)) {
            this.members = null;
            return;
        }
        if (!isValid(hero)) {
            this.members = null;
            return;
        }

        this.members = new Hero[hero.length];
        for (int i = 0; i < hero.length; i++) {
            this.members[i] = hero[i];
        }
    }

    boolean is5MemberTeam(Hero[] members) {
        if (members == null) {
            System.out.println("member is missing");
            return false;
        }

        if (members.length == 5) {
            System.out.println("full team");
            return true;
        } else if (members.length < 5) {
            System.out.println("member is missing");
            return false;
        } else {
            System.out.println("too many members");
            return false;
        }
    }

    boolean isValid(Hero[] members) {
        if (members == null || members.length != 5) {
            return false;
        }

        for (int i = 0; i < members.length; i++) {
            for (int j = i + 1; j < members.length; j++) {
                if (members[i].name.equals(members[j].name)) {
                    System.out.println("cannot select same hero: " + members[i].name);
                    return false;
                }
            }
        }
        System.out.println("valid hero selection");
        return true;
    }
}

public class AoSu2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        Hero[] members = null;
        if (N > 0) {
            members = new Hero[N];
            for (int i = 0; i < N; ++i) {
                String name = scan.next();
                int hp = scan.nextInt();
                int attkType = scan.nextInt();
                int attkDmg = scan.nextInt();
                int phyDef = scan.nextInt();
                int magDef = scan.nextInt();
                members[i] = new Hero(name, hp, attkType,
                        attkDmg, phyDef, magDef);
            }
        }
        Team t = new Team(members);
        System.out.println(t.is5MemberTeam(members));
        System.out.println(t.isValid(members));
    }
}
