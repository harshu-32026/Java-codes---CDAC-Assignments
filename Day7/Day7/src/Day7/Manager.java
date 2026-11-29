package Day7;

class Manager extends Employee {
    double bonus;

    Manager(int id, String name, double bonus) {
        super(id, name);
        this.bonus = bonus;
    }
}
