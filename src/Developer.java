public class Developer extends Employee{
    private String programmingLanguage;

    public Developer(String name, int salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void printInfo() {
        System.out.println("Id: "+ getId() + "\n Name: " + getName()+
                "\n Salary: " + getSalary()+
                "\n Programming Language: " + getProgrammingLanguage());
    }

}
