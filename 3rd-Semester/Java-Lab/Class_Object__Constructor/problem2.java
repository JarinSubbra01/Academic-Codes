/*
 * 2.	Write a program to create an Employee class that includes the attributes for employee_id, employee_name, basic_salary, bonus, overtime_pay, insurance, and taxes. Provide appropriate methods for calculating net salary and displaying information. 
    Net salary = (Basic + Bonus + Overtime) – (Insurance + Tax)

 */

class Employee{
    int employee_id;
    String employee_name;
    double basic_salary;
    double bonus;
    double overtime_pay;
    double insurance;
    double taxes;
    double net_salary;
    Employee(int employee_id,String employee_name,double basic_salary,double bonus,double overtime_pay,double insurance,double taxes){
        this.employee_id=employee_id;
        this.employee_name=employee_name;
        this.basic_salary=basic_salary;
        this.bonus=bonus;
        this.overtime_pay=overtime_pay;
        this.insurance=insurance;
        this.taxes=taxes;
    }
    void calculateNetSalary() {
        net_salary = (basic_salary + bonus + overtime_pay) - (insurance + taxes);
    }
    void displayInfo() {
        System.out.println("Employee ID: " + employee_id);
        System.out.println("Employee Name: " + employee_name);
        System.out.println("Basic Salary: " + basic_salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Overtime Pay: " + overtime_pay);
        System.out.println("Insurance: " + insurance);
        System.out.println("Taxes: " + taxes);
        System.out.println("Net Salary: "+net_salary);
        
    }
}

public class problem2 {
    public static void main(String[] args) {
        Employee obj = new Employee(242311092,"subbra",20000,5000,1000,2000,7000);
        obj.calculateNetSalary();
        obj.displayInfo();
    }
}
