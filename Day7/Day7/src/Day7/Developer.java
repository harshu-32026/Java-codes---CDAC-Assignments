package Day7;

class Developer extends Employee {
    String programmingLanguage;

    Developer(int id, String name, String programmingLanguage) {
        super(id, name);
        this.programmingLanguage = programmingLanguage;
    }
}