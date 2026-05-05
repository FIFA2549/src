// package Game;

// import java.util.Scanner;

// class Hero {
//     String name;
//     int hp;
//     int typeattack;
//     int attack;
//     int defphysical;
//     int defw;
//     String type = "";

//     public Hero(String name, int hp, int typeattack, int attack, int defphysical, int defw) {
//         if (hp < 0 || attack < 0 || defphysical < 0 || defw < 0) {
//             System.out.println("warning: value cannot be negative");
//         }
//         this.name = name;
//         this.hp = hp;
//         this.attack = attack;
//         if (typeattack == 1) {
//             type = String.format("%d (physical)", this.attack);
//         }
//         if (typeattack == 2) {
//             type = String.format("%d (magical)", this.attack);
//         }
//         this.defphysical = defphysical;
//         this.defw = defw;
//     }

//     boolean checKAndWarn() {
//         if (hp < 0 || this.attack < 0 || defphysical < 0 || defw < 0) {
//             System.out.println("warning: value cannot be negative");
//             System.out.println("warning: value cannot be negative");
//             return false;
//         }
//         return true;
//     }

//     void printInfo() {
//         String text = String.format("Name: %s\nHP: %d\nAttack: %s \nDefense: %d (physical), %d (magical)", this.name,
//                 this.hp, type, this.defphysical, this.defw);
//         System.out.println(text);
//     }

// }

// public class AoSu1 {
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         String name = scan.next();
//         int hp = scan.nextInt();
//         int attkType = scan.nextInt();
//         int attkDmg = scan.nextInt();
//         int phyDef = scan.nextInt();
//         int magDef = scan.nextInt();

//         Hero hero = new Hero(name, hp, attkType,
//                 attkDmg, phyDef, magDef);
//         hero.printInfo();
//         System.out.println(hero.checKAndWarn());
//     }

// }