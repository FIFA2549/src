import java.util.Scanner;

class CPU {
    String name;
    int speed;
    int typeScoket;
    int typeMemory;
    boolean valid;

    // constructor
    CPU(String name, int speed, int typeScoket, int typeMemory) {
        this.name = name;
        this.speed = speed;
        this.typeScoket = typeScoket;
        this.typeMemory = typeMemory;
        this.valid = isValidSpec(name, speed, typeScoket, typeMemory);
    }

    boolean isValidSpec(String name, int speed, int typeScoket, int typeMemory) {
        if (name != null && !name.isEmpty() && speed > 0 && typeScoket > 0 && typeMemory > 0 && typeMemory <= 10) {
            return true;
        }
        return false;
    }

    void printInfo() {
        System.out.println(this.name);
        System.out.println(this.speed);
        System.out.println(this.typeScoket);
        System.out.println(this.typeMemory);
        System.out.println(this.valid);
    }
}

public class ComSpec1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String model = sc.nextLine();
        int clock = sc.nextInt();
        int socket = sc.nextInt();
        int memType = sc.nextInt();
        if (model.length() == 0 && socket % 2 == 0) {
            model = null;
        }
        CPU cpu = new CPU(model, clock, socket, memType);
        cpu.printInfo();
    }
}
