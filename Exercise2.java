//CREATE AN EMPLOYEE CLASS WITH EMPLOYEEID, NAME AND SALARY. ADD DISPLAYDETAIL() METHOD AND CREATE TWO EMPLOYEE OBJECT.

public class Exercise2 {
    public static void main(String[] args) {
        Employee2 obj = new Employee2(1, "Aaryan", 250000);
        obj.displayDetail();

        Employee2 display = new Employee2(2, "Alok", 350000);
        display.displayDetail();

    }
}

class Employee2 {
    int Empid;
    String name;
    double salary;

    Employee2(int Empid, String name, double salary) {
        this.Empid = Empid;
        this.name = name;
        this.salary = salary;
    }

    void displayDetail() {
        System.out.println(
                "\nEmployee ID is: " + Empid + "\nName of employee is:" + name + "\nEmployee salary is: " + salary);
    }

}
