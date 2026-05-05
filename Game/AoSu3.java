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

        isBalanced(this.members);
    }

    boolean isBalanced(Hero[] members) {
        if (members == null || members.length != 5) {
            return false;
        }

        boolean hasCarry = false;
        boolean hasFighter = false;
        boolean hasMage = false;
        boolean hasTank = false;

        for (int i = 0; i < members.length; i++) {
            if (members[i] instanceof Carry)
                hasCarry = true;
            if (members[i] instanceof Fighter)
                hasFighter = true;
            if (members[i] instanceof Mage)
                hasMage = true;
            if (members[i] instanceof Tank)
                hasTank = true;
        }

        if (hasCarry && hasFighter && hasMage && hasTank) {
            System.out.println("balanced team");
            return true;
        }

        System.out.print("team needs");
        if (!hasCarry)
            System.out.print(" carry");
        if (!hasFighter)
            System.out.print(" fighter");
        if (!hasMage)
            System.out.print(" mage");
        if (!hasTank)
            System.out.print(" tank");
        System.out.println();

        return false;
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

class Carry extends Hero {

    public Carry(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

class Fighter extends Hero {

    public Fighter(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

class Mage extends Hero {

    public Mage(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

class Tank extends Hero {

    public Tank(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

class Support extends Hero {

    public Support(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

class Assassin extends Hero {

    public Assassin(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
        super(name, hp, typeattack, attack, defphysical, defw);
    }

}

public class AoSu3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        Hero[] members = null;
        if (N > 0) {
            members = new Hero[N];
            for (int i = 0; i < N; ++i) {
                int type = scan.nextInt();
                String name = scan.next();
                int hp = scan.nextInt();
                int attkType = scan.nextInt();
                int attkDmg = scan.nextInt();
                int phyDef = scan.nextInt();
                int magDef = scan.nextInt();

                if (type == 1) {
                    members[i] = new Carry(name, hp, attkType, attkDmg, phyDef, magDef);
                } else if (type == 2) {
                    members[i] = new Fighter(name, hp, attkType, attkDmg, phyDef, magDef);
                } else if (type == 3) {
                    members[i] = new Mage(name, hp, attkType, attkDmg, phyDef, magDef);
                } else if (type == 4) {
                    members[i] = new Tank(name, hp, attkType, attkDmg, phyDef, magDef);
                } else if (type == 5) {
                    members[i] = new Support(name, hp, attkType, attkDmg, phyDef, magDef);
                } else if (type == 6) {
                    members[i] = new Assassin(name, hp, attkType, attkDmg, phyDef, magDef);
                }
            }
        }
        Team t = new Team(members);
        System.out.println(t.is5MemberTeam(members));
        System.out.println(t.isValid(members));
        System.out.println(t.isBalanced(members));
    }
}
