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
//                     String.format("%s, %s, %.1f, active", this.name, this.code, this.balance));
//         }

//         if (!active) {
//             System.out.println(
//                     String.format("%s, %s, %.1f, inactive", this.name, this.code, this.balance));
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

// class Saving extends Account {
//     String id;
//     String tel;
//     boolean promptPay;

//     // constructor
//     Saving(String name, String code, double balance) {
//         // call constructor of Account
//         super(name, code, balance);

//         id = "";
//         tel = "";
//         promptPay = false;
//         System.out.println("Saving account");

//     }

//     @Override
//     void printInfo() {
//         super.printInfo();
//         if (promptPay) {
//             System.out.print("PromptPay");
//             if (!id.equals(""))
//                 System.out.print(", " + id);

//             if (!tel.equals(""))
//                 System.out.print(", " + tel);
//             System.out.println();
//         } else {
//             System.out.println("no PromptPay");
//         }
//     }

//     boolean openPromptPay(int type, String data) {
//         if (type == 1 && data.length() == 13) {
//             id = data;
//             promptPay = true;
//             return promptPay;
//         }

//         else if (type == 2 && data.length() == 10) {
//             tel = data;
//             promptPay = true;
//             return promptPay;
//         }
//         return false;

//     }
// }

// class FixedDeposit extends Account {
//     // infiled
//     double fixedAmount;

//     // constructor of fixeddeposit
//     FixedDeposit(String name, String code, double balance, double fixedAmount) {
//         // call construtor of account
//         super(name, code, balance);

//         this.fixedAmount = fixedAmount;

//         System.out.println(String.format("FixedDeposit account with %.1f", fixedAmount));
//     }

//     @Override
//     boolean deposit(double dep) {
//         // more fixedAmount
//         if (dep >= fixedAmount) {

//             // call method of class mom
//             return super.deposit(dep);
//         } else {
//             System.out.print("deposit less than " + String.format("%.1f ", fixedAmount));
//             return false;
//         }
//     }

// }

// class CurrentAccount extends Account {
//     double overDraft;

//     // constructor
//     CurrentAccount(String name, String code, double balance, double overDraft) {
//         // call construtor of Accont
//         super(name, code, balance);

//         this.overDraft = overDraft;
//         System.out.println("Current account with overdraft " + String.format("%.1f", this.overDraft));
//     }

//     @Override
//     boolean withdrawn(double wdrawn) {
//         if (active && (balance - wdrawn) >= -overDraft) {
//             balance -= wdrawn;

//             if (balance < 0) {
//                 System.out.print(String.format("%.1f overdraft ", balance));
//             }

//             else {
//                 System.out.print(String.format("%.1f ", balance));
//             }

//             return true;
//         } else {
//             return false;
//         }
//     }
// }

// public class BankAccount3 {
//     public static void main(String[] args) {

//         Scanner scan = new Scanner(System.in);

//         Saving sAcc = null;
//         FixedDeposit fAcc = null;
//         CurrentAccount cAcc = null;

//         for (int t = 1; t <= 3; t++) {

//             String name = scan.nextLine();
//             String code = scan.nextLine();
//             double money1 = scan.nextDouble();

//             if (t == 1) {

//                 scan.nextLine();
//                 sAcc = new Saving(name, code, money1);

//             } else if (t == 2) {

//                 double money2 = scan.nextDouble();
//                 scan.nextLine();
//                 fAcc = new FixedDeposit(name, code, money1, money2);

//             } else {

//                 double money2 = scan.nextDouble();
//                 scan.nextLine();
//                 cAcc = new CurrentAccount(name, code, money1, money2);

//             }

//         }

//         int N = scan.nextInt();

//         for (int i = 0; i < N; i++) {

//             int accType = scan.nextInt();
//             int menu = scan.nextInt();

//             switch (accType) {

//                 case 1:

//                     switch (menu) {

//                         case 1:
//                             sAcc.printInfo();
//                             break;

//                         case 2:
//                             System.out.println(sAcc.checkBalance());
//                             break;

//                         case 3:
//                             sAcc.closeAccount();
//                             break;

//                         case 4:
//                             sAcc.deposit(scan.nextDouble());
//                             break;

//                         case 5:
//                             sAcc.withdrawn(scan.nextDouble());
//                             break;
//                     }

//                     break;

//                 case 2:

//                     switch (menu) {

//                         case 1:
//                             fAcc.printInfo();
//                             break;

//                         case 2:
//                             System.out.println(fAcc.checkBalance());
//                             break;

//                         case 3:
//                             fAcc.closeAccount();
//                             break;

//                         case 4:
//                             fAcc.deposit(scan.nextDouble());
//                             break;

//                         case 5:
//                             fAcc.withdrawn(scan.nextDouble());
//                             break;
//                     }

//                     break;

//                 case 3:

//                     switch (menu) {

//                         case 1:
//                             cAcc.printInfo();
//                             break;

//                         case 2:
//                             System.out.println(cAcc.checkBalance());
//                             break;

//                         case 3:
//                             cAcc.closeAccount();
//                             break;

//                         case 4:
//                             cAcc.deposit(scan.nextDouble());
//                             break;

//                         case 5:
//                             System.out.println(cAcc.withdrawn(scan.nextDouble()));
//                             break;
//                     }

//                     break;

//             }

//         }

//         scan.close();

//     }
// }
