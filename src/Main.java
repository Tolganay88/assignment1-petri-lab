public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Tolganay", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 65, 1.2));
        dish.add(new Microbe("Tiny", "Bacillus", 55, 0.5));
        dish.add(new Microbe("Giant", "Bacillus", 40, 6.0));
        dish.add(new Microbe("Luna", "Spirillum", 60, 1.5));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(25);
            }
            int born = dish.tick();
            System.out.println("--- Tick " + t + " (new daughters: " + born + ") ---");
            dish.printReport();

            if (t == 6) {
                int removed = dish.removeDead();
                System.out.println("Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("Final dish: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
