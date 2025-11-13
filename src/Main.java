public class Main {
    public static void main(String[] args) {

        Manager manager = new Manager("Ana", 5000, 40, 5);
        Developer developer = new Developer("Mihai", 4000, 30, 3);

        manager.showDetails();
        developer.showDetails();

        System.out.println("Manager bonus: " + manager.calculateBonus());
        System.out.println("Developer bonus: " + developer.calculateBonus());

        System.out.println("Manager bonus cu extra: " + manager.calculateBonus(200));
        System.out.println("Developer bonus cu extra: " + developer.calculateBonus(150));
    }
}