class Developer extends Employee {
    private int numberOfProjects;

    public Developer(String name, double salary, int age, int numberOfProjects) {
        super(name, salary, age);
        this.numberOfProjects = numberOfProjects;
    }

    public int getNumberOfProjects() {
        return numberOfProjects;
    }

    public void setNumberOfProjects(int numberOfProjects) {
        this.numberOfProjects = numberOfProjects;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }

    public double calculateBonus(int bonusPerProject) {
        return getSalary() * 0.15 + bonusPerProject * numberOfProjects;
    }

    @Override
    public void showDetails() {
        System.out.println("Employee detalii: Developer are " + numberOfProjects + " proiecte.");
    }
}