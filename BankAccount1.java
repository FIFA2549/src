// import java.util.Scanner;

// class Account {
//     // infiled
//     String name;
//     String code;
//     double balance;
//     boolean active;

//     public Account(String name, String code, double balance) {
//         this.name = name;
//         this.code = code;
//         this.balance = balance;
//         System.out.println("Open account");
//         active = true;
//     }

//     void printInfo() {
//         if (active) {
//             System.out.println(
//                     this.name + ", " + this.code + ", " + String.format("%.1f", this.balance) + ", " + "active");
//         }

//         if (!active) {
//             System.out.println(
//                     this.name + ", " + this.code + ", " + String.format("%.1f", this.balance) + ", " + "inactive");
//         }
//     }

//     double checkBalance() {
//         return balance;
//     }

//     void closeAccount() {
//         active = false;
//         printInfo();
//     }

//     boolean deposit(double dep) {
//         if (active) {
//             this.balance += dep;
//             System.out.printf("%.1f true\n", this.balance);
//             return true;
//         } else {
//             System.out.println("false");
//             return false;
//         }
//     }

//     boolean withdrawn(double wdrawn) {
//         if (active && balance >= wdrawn) {
//             balance -= wdrawn;
//             System.out.printf("%.1f true\n", this.balance);
//             return true;
//         } else {
//             System.out.println("false");
//             return false;
//         }

//     }

// }

// public class BankAccount1 {
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         String name = scan.nextLine();
//         String code = scan.nextLine();
//         double money = scan.nextDouble();
//         Account Ac = new Account(name, code, money);
//         int N = scan.nextInt();
//         for (int i = 0; i < N; ++i) {
//             int cmd = scan.nextInt();
//             if (cmd == 1) {
//                 Ac.printInfo();
//             } else if (cmd == 2) {
//                 System.out.println(Ac.checkBalance());
//             } else if (cmd == 3) {
//                 Ac.closeAccount();
//             } else if (cmd == 4) {
//                 double dep = scan.nextDouble();
//                 Ac.deposit(dep);
//             } else if (cmd == 5) {
//                 double wdep = scan.nextDouble();
//                 Ac.withdrawn(wdep);
//             }
//         }
//         scan.close();
//     }
// }