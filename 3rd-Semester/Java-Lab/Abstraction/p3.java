interface Department {
    String deptName = "Computer Science";
    String head = "Shamim Ahmad";

    void printDeptName();
    void printDeptHead();
}

class Office implements Department {
    private String officeName;
    private String officeLocation;
    private int numberOfEmployees;

    void setOfficeInfo(String officeName, String officeLocation, int numberOfEmployees) {
        this.officeName = officeName;
        this.officeLocation = officeLocation;
        this.numberOfEmployees = numberOfEmployees;
    }

    String getOfficeName() {
        return officeName;
    }

    String getOfficeLocation() {
        return officeLocation;
    }

    int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    void displayOfficeDetails() {
        System.out.println("Office Name: " + officeName);
        System.out.println("Office Location: " + officeLocation);
        System.out.println("Number of Employees: " + numberOfEmployees);
        System.out.println();
    }

    public void printDeptName() {
        System.out.println("Department Name: " + deptName);
    }

    public void printDeptHead() {
        System.out.println("Department Head: " + head);
    }
}

public class p3 {
    public static void main(String[] args) {
        Office office = new Office();
        office.setOfficeInfo("Admin Office", "Rajshahi", 25);

        office.displayOfficeDetails();
        office.printDeptName();
        office.printDeptHead();
    }
}
