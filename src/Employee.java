public abstract class Employee {
    private long id;
    private String name;
    private int salary;
    private static int counter = 0;

    public Employee(String name, int salary) {
        this.id = counter++;
        this.name = name;
        this.salary = salary;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Employee.counter = counter;
    }

    public void printInfo(){
        System.out.println("ID: " + getId() );
        System.out.println("Name: " + getName() );
        System.out.println("Salary: " + getSalary() );
    }

  public void increaseSalary(double percent){
        if(percent<0){
            salary+=salary*percent/100;
        }
  }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
