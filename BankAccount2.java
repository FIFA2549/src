import java.util.Scanner;

class Account {
    // infiled
    String name;
    String code;
    double balance;
    boolean active;

    public Account(String name, String code, double balance) {
        this.name = name;
        this.code = code;
        this.balance = balance;
        System.out.println("Open account");
        active = true;
    }

    void printInfo() {
        if (active) {
            System.out.println(
                    this.name + ", " + this.code + ", " + String.format("%.1f", this.balance) + ", " + "active");
        }

        if (!active) {
            System.out.println(
                    this.name + ", " + this.code + ", " + String.format("%.1f", this.balance) + ", " + "inactive");
        }
    }

    double checkBalance() {
        return balance;
    }

    void closeAccount() {
        active = false;
        printInfo();
    }

    boolean deposit(double dep) {
        if (active) {
            this.balance += dep;
            System.out.printf("%.1f true\n", this.balance);
            return true;
        } else {
            System.out.println("false");
            return false;
        }
    }

    boolean withdrawn(double wdrawn) {
        if (active && balance >= wdrawn) {
            balance -= wdrawn;
            System.out.printf("%.1f true\n", this.balance);
            return true;
        } else {
            System.out.println("false");
            return false;
        }

    }

}

class Saving extends Account {
    String id;
    String tel;
    boolean promptPay;

    // constructor
    Saving(String name, String code, double balance) {
        // call constructor of Account
        super(name, code, balance);

        id = "";
        tel = "";
        promptPay = false;
        System.out.println("Saving account");

    }

    @Override
    void printInfo() {
        if (active) {
            String text = String.format("%s %s %1.f active", name, code, balance);
            System.out.println(text);
            // System.out.printf("%s %s %1.f active\n",name,code,balance);
        } else
            System.out.println(name + ", " + code + ", " + String.format("%.1f", balance) + ", inactive");

        if (promptPay) {
            System.out.print("PromptPay");
            if (!id.equals(""))
                System.out.print(", " + id);

            if (!tel.equals(""))
                System.out.print(", " + tel);
            System.out.println();
        } else {
            System.out.println("no PromptPay");
        }
    }

    boolean openPromptPay(int type, String data) {
        if (type == 1 && data.length() == 13) {
            id = data;
            promptPay = true;
            return promptPay;
        }

        else if (type == 2 && data.length() == 10) {
            tel = data;
            promptPay = true;
            return promptPay;
        }
        return false;

    }
}

public class BankAccount2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        String code = scan.nextLine();
        double money = scan.nextDouble();
        Saving Ac = new Saving(name, code, money);
        int N = scan.nextInt();
        for (int i = 0; i < N; ++i) {
            int cmd = scan.nextInt();
            if (cmd == 1) {
                Ac.printInfo();
            } else if (cmd == 2) {
                System.out.println(Ac.checkBalance());
            } else if (cmd == 3) {
                Ac.closeAccount();
            } else if (cmd == 4) {
                double dep = scan.nextDouble();
                Ac.deposit(dep);
            } else if (cmd == 5) {
                double wdep = scan.nextDouble();
                Ac.withdrawn(wdep);
            } else if (cmd == 6) {
                int subMenu = scan.nextInt();
                String number = scan.nextLine().strip();
                System.out.println(Ac.openPromptPay(subMenu, number));
            }
        }
        scan.close();
    }
}