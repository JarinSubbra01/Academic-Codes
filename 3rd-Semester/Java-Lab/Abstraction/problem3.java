
import javax.sound.sampled.SourceDataLine;

/*3.	Create an interface named Department with variables(as constants) ‘deptName’ and ‘head’ including abstract methods such as: 
	printDeptName()
	printDeptHead()
Create a class named Office with attributes ‘officeName’, ‘officeLocation’, and ‘numberOfEmployees’ and include methods such as:
	setOfficeInfo()
	getOfficeName()
	getOfficeLocation()
	getNumberOfEmployees()
	displayOfficeDetails()
Create a class named Employee extending Office and implementing the Department interface (by overriding the abstract methods). This class should include attributes like ‘employeeId’, ’employeeName’, ‘position’ and include methods such as:
	setEmployeeInfo()
	getEmployeeId()
	getEmployeeName()
	getPosition()
	displayEmployeeDetails()
Now, in the main() method create objects of both Employee and Office class and invoke the functions.
 */

interface Department{
    String deptname = "CSE";
    String head = "Md. Shamim Ahmed";
    void printDeptName();
    void printDeptHead();
}

class Office{
    String officeName, officeLocation, numOfEmp;
    void setOfficeInfo(String officeName, String officeLocation, String numOfEmp){
        this.officeName =officeName;
        this.officeLocation = officeLocation;
        this.numOfEmp = numOfEmp ;
    }
    void getOfficeName(){
        System.out.println("office name: "+ officeName);
    }
    
    void getOfficeLocation(){
        System.out.println("office location: " + officeLocation);
    }
    void getNumberOfEmployees(){
        System.out.println("Number of employees: " + numOfEmp);
    }
    void displayOfficeDetails(){
        getOfficeName();
        getOfficeLocation();
        getNumberOfEmployees();
    }
}

class Employee extends Office implements Department{
    String empID, empName, empPos;
    void setEmployeeInfo(String empID, String empName, String empPos){
        this.empID = empID;
        this.empName = empName;
        this.empPos = empPos;
    }
    void getEmployeeId(){
        System.out.println("Employee ID: "+ empID);
    }
    
    void getEmployeeName(){
        System.out.println("Employee Name: " + empName);
    }
    void getPosition(){
        System.out.println("Employee position: " + empPos);
    }
    @Override
    public  void printDeptHead(){
        System.out.println("Head: "+ head);
    }
    @Override
    public void printDeptName(){
        System.out.println("department name: "+ deptname);
    }
    void displayEmployeeDetails(){
        printDeptName();
        printDeptHead();
        getEmployeeId();
        getEmployeeName();
        getPosition();
    }

}

public class problem3 {
    public static void main(String[] args) {
        Office off = new Office();
        off.setOfficeInfo("brainstation - 23", "Dhaka", "200");
        off.displayOfficeDetails();

        Employee emp = new Employee();
        emp.setEmployeeInfo("92", "subbra", "software engineer");
        emp.displayEmployeeDetails();
        
    }
}
