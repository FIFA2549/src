// package Class_s;

// import java.util.ArrayList;
// import java.util.Scanner;

// class Kaiju {
//     // infiled
//     String NameBoss;
//     String Level;
//     Integer hieght;
//     Integer weight;
//     ArrayList<String> attribuit = new ArrayList<String>();
//     String Description;

//     public Kaiju() {
//         this.NameBoss = "unkonw";
//         this.Level = "unkonw";
//         this.hieght = null;
//         this.weight = null;
//         this.attribuit = new ArrayList<>();
//         this.attribuit.add("unknown");
//         this.Description = "unknow";
//     }

//     public Kaiju(String NameBoss) {
//         this.NameBoss = NameBoss;
//         this.Level = "unkonw";
//         this.hieght = null;
//         this.weight = null;
//         this.attribuit = new ArrayList<>();
//         this.attribuit.add("unknown");
//         this.Description = "unknow";
//     }

//     public Kaiju(String nameBoss, String level, Integer hieght, Integer weight, ArrayList<String> attribuit,
//             String description) {
//         this.NameBoss = nameBoss;
//         this.Level = level;
//         this.hieght = hieght;
//         this.weight = weight;
//         this.attribuit = attribuit;
//         this.Description = description;
//     }

//     void PrintDetail() {
//         System.out.println("Kaiju : " + this.NameBoss);
//         System.out.println("< Category: Category " + this.Level + " >");
//         if (this.hieght == null) {
//             System.out.println("Height: unknown");
//         } else {
//             double meter = this.hieght / 3.2808;
//             System.out.println("Height: " + this.hieght + " feet (" + meter + " meters)");
//         }
//         if (this.weight == null) {
//             System.out.println("Weight: unknown");
//         } else {
//             System.out.println("Weight: " + this.weight + " tons");
//         }
//         System.out.println();

//     }

// }

// public class PacificRim {
//     public static void main(String[] args) {
//         // TODO code application logic here
//         Scanner sc = new Scanner(System.in);
//         // Jaeger j = null;
//         Kaiju k = null;

//         int typeK = sc.nextInt();
//         if (typeK == 0) {
//             k = new Kaiju();
//         } else if (typeK == 1) {
//             String name = sc.next();
//             k = new Kaiju(name);
//         } else if (typeK == 2) {
//             String name = sc.next();
//             String Category = sc.next();
//             int Height = sc.nextInt();
//             int Weight = sc.nextInt();
//             String strp = sc.nextLine();
//             strp = sc.nextLine();
//             String Power[] = strp.split(",");
//             String Description = sc.nextLine();
//             k = new Kaiju(name, Category, Height, Weight, Power, Description);
//         }

//         // int typeJ = sc.nextInt();

//         // if (typeJ == 0) {
//         // j = new Jaeger();
//         // } else if (typeJ == 1) {
//         // String t = sc.nextLine();
//         // String name = sc.nextLine();
//         // j = new Jaeger(name);
//         // } else if (typeJ == 2) {
//         // String temp = sc.nextLine();
//         // String name = sc.nextLine();
//         // String CoO = sc.nextLine();
//         // int mark = sc.nextInt();
//         // double h = sc.nextDouble();
//         // temp = sc.nextLine();
//         // String str = sc.nextLine();
//         // String strp[] = str.split(",");
//         // String str2 = sc.nextLine();
//         // String strw[] = str2.split(",");
//         // j = new Jaeger(name, CoO, mark, h, strp, strw);
//         // }

//         System.out.println("====================");
//         j.PrintDetail();
//         System.out.println("VS");
//         k.PrintDetail();
//         System.out.println("====================");

//     }

// }
