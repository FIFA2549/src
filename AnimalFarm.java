import java.util.Scanner;

class Animal {
    static int count = 0;
    String id;
    int maxFood;
    int curFood;

    public Animal(int maxFood) {
        this.maxFood = maxFood;
        count++;
        this.id = "Animal_" + count;
    }

    void eat(int food) {
        curFood += food;
        if (curFood > maxFood) {
            curFood = maxFood;
        }
    }

    void printInfo() {
        String text = String.format("%s %d/%d", id, curFood, maxFood);
        System.out.println(text);
    }
}

class Cow extends Animal {

    public Cow(int maxFood) {
        super(maxFood);
    }

}

class Sheep extends Animal {

    public Sheep() {
        super(30);
    }

    @Override
    void eat(int food) {
        int halfFood = food / 2;
        super.eat(halfFood);
    }
}

public class AnimalFarm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // init animals
        int numAnimals = sc.nextInt();
        Animal[] animals = new Animal[numAnimals];
        for (int i = 0; i < numAnimals; ++i) {
            String type = sc.next();
            if (type.equals("Cow")) {
                int maxFood = sc.nextInt();
                // TODO: write your code here
                animals[i] = new Cow(maxFood);
            } else if (type.equals("Sheep")) {
                // TODO: write your code here
                animals[i] = new Sheep();
            } else {
                int maxFood = sc.nextInt();
                // TODO: write your code here
                animals[i] = new Animal(maxFood);
            }
        }
        // eat
        while (true) {
            int index = sc.nextInt();
            if (index == -1) {
                break;
            }
            int food = sc.nextInt();
            // TODO: write your code here
            animals[index].eat(food);
        }
        // filter
        String report = sc.next();
        // TODO: write your code here
        if (report.equals("All")) {
            for (Animal a : animals) {
                a.printInfo();
            }
        } else if (report.equals("Cow")) {
            for (Animal a : animals) {
                if (a instanceof Cow) {
                    a.printInfo();
                }
            }
            
        } else if (report.equals("Sheep")) {
            for (Animal a : animals) {
                if (a instanceof Sheep) {
                    a.printInfo();
                }
            }
        } else if (report.equals("Other")) {
            for (Animal a : animals) {
                if (!(a instanceof Sheep) && !(a instanceof Cow)) {
                    a.printInfo();
                }
            }
        }
        // for (int j = 0; j < numAnimals; j++) {
        // if (animals[j].equals("All")) {
        // animals[j].printInfo();
        // } else if (animals[j].equals("Cow")) {
        // animals[j].printInfo();
        // } else if (animals[j].equals("Sheep")) {
        // animals[j].printInfo();
        // } else if (!(animals[j].equals("Cow")) && !((animals[j].equals("Sheep")))) {
        // animals[j].printInfo();
        // }

        // }
    }
}
