import java.util.Scanner;

class Component {
    String name;
    int typeScoket;
    int typeMemory;
    boolean valid;

    public Component(String name, int typeScoket, int typeMemory) {
        this.name = name;
        this.typeScoket = typeScoket;
        this.typeMemory = typeMemory;
    }

    boolean isValidSpec(String name, int typeScoket, int typeMemory) {
        if (name != null && !name.isEmpty() && typeScoket > 0 && (typeMemory > 0 && typeMemory <= 10)) {
            return true;
        }
        return false;
    }

    void printInfo() {
        System.out.println(valid);
        String cpu = String.format("%s\n%d\n%d", this.name, this.typeScoket, typeMemory);
        System.out.println(cpu);
    }
}

class CPU2 extends Component {
    int speed;

    public CPU2(String name, int speed, int typeScoket, int typeMemory) {
        super(name, typeScoket, typeMemory);
        this.speed = speed;
        valid = super.isValidSpec(name, typeScoket, typeMemory) && speed > 0;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println(this.speed);
    }

}

class Mainbord2 extends Component {

    public Mainbord2(String name, int typeScoket, int typeMemory) {
        super(name, typeScoket, typeMemory);
        valid = super.isValidSpec(name, typeScoket, typeMemory);

    }
}

public class Classjoin {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String model = scan.nextLine();
        int clocks = scan.nextInt();
        int socket = scan.nextInt();
        int memType = scan.nextInt();

        if (model.length() == 0 && socket % 2 == 0) {
            model = null;
        }
        Component cpu = new CPU2(model, clocks, socket, memType);
        cpu.printInfo();

        scan.nextLine();
        model = scan.nextLine();
        socket = scan.nextInt();
        memType = scan.nextInt();
        if (model.length() == 0 && socket % 2 == 0) {
            model = null;
        }
        Component mb = new Mainbord2(model, socket, memType);
        mb.printInfo();
    }
}
