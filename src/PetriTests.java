public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // 1. Normal cases
        Microbe m1 = new Microbe("Alpha", "E.coli", 60, 1.5);
        check("normal: constructor sets fields",
                m1.getName().equals("Alpha") && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 60 && m1.getSize() == 1.5
                        && m1.getGeneration() == 1 && m1.isAlive());

        m1.eat(25);
        check("normal: eat increases energy and allows divide", m1.getEnergy() == 85 && m1.canDivide());

        Microbe d1 = m1.divide();
        check("normal: divide splits energy and increments generation",
                d1 != null && m1.getEnergy() == 42 && d1.getEnergy() == 42
                        && d1.getGeneration() == 2 && d1.getName().equals("Alpha-g2"));

        PetriDish dish = new PetriDish("Lab", 3);
        dish.add(new Microbe("A", "S1", 20, 1.0));
        dish.add(new Microbe("B", "S1", 50, 1.0));
        check("normal: strongest returns highest energy microbe",
                dish.strongest() != null && dish.strongest().getName().equals("B"));

        // 2. Boundary cases
        Microbe mZeroEnergy = new Microbe("Zero", "S1", 0, 0.5);
        check("boundary: energy 0 and size 0.5 are valid and alive",
                mZeroEnergy.getEnergy() == 0 && mZeroEnergy.getSize() == 0.5 && mZeroEnergy.isAlive());

        mZeroEnergy.live();
        check("boundary: live() with 0 energy kills microbe",
                !mZeroEnergy.isAlive() && mZeroEnergy.getEnergy() == 0);

        Microbe mMax = new Microbe("Max", "S1", 100, 10.0);
        check("boundary: energy 100 and size 10.0 are valid",
                mMax.getEnergy() == 100 && mMax.getSize() == 10.0 && mMax.metabolism() == 30);

        Microbe m79 = new Microbe("Almost", "S1", 79, 1.0);
        Microbe m80 = new Microbe("Ready", "S1", 80, 1.0);
        check("boundary: canDivide false at 79, true at 80", !m79.canDivide() && m80.canDivide());

        // 3. Invalid cases
        Microbe mBad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid: constructor replaces invalid values with defaults",
                mBad.getName().equals("microbe") && mBad.getSpecies().equals("unknown")
                        && mBad.getEnergy() == 50 && mBad.getSize() == 1.0);

        check("invalid: setName and setSize reject bad inputs",
                !mBad.setName("") && !mBad.setSize(0.49) && !mBad.setSize(10.01) && !mBad.setSize(Double.NaN));

        mBad.eat(Integer.MAX_VALUE);
        check("invalid: huge food caps energy at 100 without overflow", mBad.getEnergy() == 100);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid: dish defaults label and capacity",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null));

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
