public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Petri-01", 15);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid microbe created: " + invalid);
        dish.add(invalid);

        Microbe m1 = new Microbe("Ansar", "E.coli", 85, 1.0);
        Microbe m2 = new Microbe("Sherz", "E.coli", 70, 4.0);
        Microbe m3 = new Microbe("Buka", "B.subtilis", 60, 5.0);
        Microbe m4 = new Microbe("Siko", "B.subtilis", 40, 1.5);
        Microbe m5 = new Microbe("Abilmansur", "E.coli", 50, 2.0);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        for (int t = 1; t <= 8; t++) {
            if (t == 1) {
                dish.feedAll(15);
            } else if (t == 2) {
                dish.feedAll(10);
            }

            int born = dish.tick();
            int removed = dish.removeDead();
            System.out.println("Tick " + t + " finished: born=" + born + ", removedDead=" + removed);
            dish.printReport();
        }

        System.out.println("--- Final Summary ---");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.2f%n", dish.averageEnergy());
    }
}