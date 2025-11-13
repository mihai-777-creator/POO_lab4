class Manager extends Employee {
    private int numberOfEmployees;

    public Manager(String name, double salary, int age, int numberOfEmployees) {
        super(name, salary, age);
        this.numberOfEmployees = numberOfEmployees;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.2;
    }

    public double calculateBonus(int bonusPerEmployee) {
        return getSalary() * 0.2 + bonusPerEmployee * numberOfEmployees;
    }

    @Override
    public void showDetails() {
        System.out.println("Employee detalii: Managerul are " + numberOfEmployees + " lucratori.");
    }
}