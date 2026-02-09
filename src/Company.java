public class Company {
    private String companyName;
    private Employee[] employees;
    private int count;

    public Company(String companyName, int size) {
        this.companyName = companyName;
        this.employees = new Employee[size];
        this.count = 0;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void addEmployee(Employee e){
        employees[count++] = e;
    }
    
    public void printAllEmployees() {
        for (int i = 0; i < count; i++) {
           employees[i].printInfo();

        }
    }

    public Employee findEmployeeById(long id){
        for (int i = 0; i < count; i++) {
            if (employees[i].getId() == id){
                return employees[i];
            }
        } return null;
    }

    public void printOnlyDevelopers(){
        for (int i = 0; i < count; i++) {
            if(employees[i] instanceof Developer){
                employees[i].printInfo();
            }
        }
    }
}
