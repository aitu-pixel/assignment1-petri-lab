public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Microbe normal = new Microbe("N1", "E.coli", 80, 2.0);
        check("normal fields initialized",
                normal.getName().equals("N1")
                        && normal.getSpecies().equals("E.coli")
                        && normal.getEnergy() == 80
                        && normal.getSize() == 2.0
                        && normal.getGeneration() == 1
                        && normal.isAlive());

        check("metabolism for size 2.0 is 6", normal.metabolism() == 6);

        Microbe child = normal.divide();
        check("divide splits energy and increments generation",
                child != null
                        && normal.getEnergy() == 40
                        && child.getEnergy() == 40
                        && child.getGeneration() == 2
                        && child.getName().equals("N1-g2")
                        && child.getSpecies().equals("E.coli"));

        PetriDish dish = new PetriDish("LabDish", 5);
        check("dish add and count work", dish.add(normal) && dish.add(child) && dish.getCount() == 2);

        Microbe boundary = new Microbe("Edge", "Sp", 0, 0.5);
        check("energy 0 stays alive until first live()", boundary.isAlive() && boundary.getEnergy() == 0);

        boundary.live();
        check("energy 0 with metabolism dies on live()", !boundary.isAlive() && boundary.getEnergy() == 0);

        Microbe capTest = new Microbe("Cap", "Sp", 90, 1.0);
        check("eat caps energy at 100 without overflow", capTest.eat(Integer.MAX_VALUE) && capTest.getEnergy() == 100);

        check("setSize allows exact upper bound 10.0", capTest.setSize(10.0) && capTest.getSize() == 10.0);

        Microbe invalid = new Microbe("   ", null, 150, -1.0);
        check("invalid constructor args fall back to defaults",
                invalid.getName().equals("microbe")
                        && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50
                        && invalid.getSize() == 1.0);

        check("setName rejects blank and null", !invalid.setName("  ") && !invalid.setName(null) && invalid.getName().equals("microbe"));
        check("setSize rejects NaN and out-of-range", !invalid.setSize(Double.NaN) && !invalid.setSize(0.49) && !invalid.setSize(10.1));
        check("dead microbe cannot eat", !boundary.eat(20) && boundary.getEnergy() == 0);

        PetriDish tinyDish = new PetriDish("", 0);
        check("invalid dish label and capacity use defaults", tinyDish.getLabel().equals("dish") && tinyDish.getCapacity() == 10);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}