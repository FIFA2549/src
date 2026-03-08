// import java.util.Scanner;

// class CPU {
//     String name;
//     int speed;
//     int typeScoket;
//     int typeMemory;
//     boolean valid;

//     // constructor
//     CPU(String name, int speed, int typeScoket, int typeMemory) {
//         this.name = name;
//         this.speed = speed;
//         this.typeScoket = typeScoket;
//         this.typeMemory = typeMemory;
//         this.valid = isValidSpec(name, speed, typeScoket, typeMemory);
//     }

//     boolean isValidSpec(String name, int speed, int typeScoket, int typeMemory) {
//         if (name != null && !name.isEmpty() && speed > 0 && typeScoket > 0 && typeMemory > 0 && typeMemory <= 10) {
//             return true;
//         }
//         return false;
//     }

//     void printInfo() {
//         System.out.println(this.name);
//         System.out.println(this.speed);
//         System.out.println(this.typeScoket);
//         System.out.println(this.typeMemory);
//         System.out.println(this.valid);
//     }
// }

// class MainBorad {
//     String name;
//     int typeScoket;
//     int typeMemory;
//     boolean valid;

//     // constructor
//     MainBorad(String name, int typeScoket, int typeMemory) {
//         this.name = name;
//         this.typeScoket = typeScoket;
//         this.typeMemory = typeMemory;
//         this.valid = isValidSpec(name, typeScoket, typeMemory);
//     }

//     boolean isValidSpec(String name, int typeScoket, int typeMemory) {
//         if (name != null && !name.isEmpty() && typeScoket > 0 && (typeMemory > 0 && typeMemory <= 10)) {
//             return true;
//         }
//         return false;
//     }

//     void printInfo() {
//         System.out.println(this.name);
//         System.out.println(this.typeScoket);
//         System.out.println(this.typeMemory);
//         System.out.println(this.valid);
//     }
// }

// class Computer {
//     CPU cpu;
//     MainBorad mainBorad;
//     boolean validcom;

//     Computer(CPU cpu, MainBorad mainBorad) {
//         this.cpu = cpu;
//         this.mainBorad = mainBorad;
//         this.validcom = isValidCom();
//     }

//     boolean isValidCom() {
//         if (cpu.typeScoket == mainBorad.typeScoket && cpu.typeMemory == mainBorad.typeMemory && (cpu.valid
//                 && mainBorad.valid)) {
//             return true;
//         }
//         return false;
//     }

//     void printInfo() {
//         if (validcom) {
//             System.out.println(cpu.name);
//             System.out.println(cpu.speed);
//             System.out.println(mainBorad.name);
//             System.out.println(cpu.typeScoket);
//             System.out.println(cpu.typeMemory);
//         } else {
//             System.out.println("Invalid Spec");
//             cpu.printInfo();
//             mainBorad.printInfo();
//         }
//     }
// }

// public class ComSpec2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String model = sc.nextLine();
//         int clock = sc.nextInt();
//         int socket = sc.nextInt();
//         int memType = sc.nextInt();
//         if (model.length() == 0 && socket % 2 == 0) {
//             model = null;
//         }
//         CPU cpu = new CPU(model, clock, socket, memType);
//         sc.nextLine(); // skip new line character
//         model = sc.nextLine();
//         socket = sc.nextInt();
//         memType = sc.nextInt();
//         if (model.length() == 0 && socket % 2 == 0) {
//             model = null;
//         }
//         MainBorad mb = new MainBorad(model, socket, memType);
//         Computer com = new Computer(cpu, mb);
//         com.printInfo();
//     }
// }
