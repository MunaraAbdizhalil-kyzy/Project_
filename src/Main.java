//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Company company =new Company("Java company",6);

    Manager manager1 = new Manager("Sumaya",35000,2000);
    Manager manager2 = new Manager("Fatima",40000,3000);

    Developer developer1 = new Developer("Nurislam",65000,"Java");
    Developer developer2 = new Developer("Alihan",60000,"C++");


    company.addEmployee(manager1);
    company.addEmployee(manager2);
    company.addEmployee(developer1);
    company.addEmployee(developer2);

    System.out.println("----Info about all Employees: ");
    company.printAllEmployees();

    System.out.println();
    System.out.println("Get the employees by id: ");
    System.out.println(company.findEmployeeById(2));

    System.out.println();
    System.out.println("Printing only Developers: ");
    company.printOnlyDevelopers();
}
