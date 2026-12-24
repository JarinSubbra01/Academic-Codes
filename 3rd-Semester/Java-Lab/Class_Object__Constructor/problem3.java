/*3.	Write a Java program for a Candidate class with attributes RNo, name, score, and remarks. Include methods assign_remarks() to set remarks based on score (≥50 = "selected", else "not selected") and display() to print details. *///


class Candidate {
    int RNo;
    String name;
    double score;
    String remarks;
    Candidate(int r, String n, double s) {
        RNo = r;
        name = n;
        score = s;
    }
    void assign_remarks() {
        if (score >= 50)
            remarks = "selected";
        else
            remarks = "not selected";
    }
    void display() {
        System.out.println("Roll No: " + RNo);
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Remarks: " + remarks);
    }
}


public class problem3 {
    public static void main(String[] args) {
        Candidate obj = new Candidate(242311099, "asif", 40);
        obj.assign_remarks();
        obj.display();
    }
}
