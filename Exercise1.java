//CREATE STUDENT CLASS WITH NAME, ROLL NO., AND BRANCH FIELDS. CREATE TWO OBJECTS ASSIGN VALUES AND DISPLAY EACH STUDENTS DETAIL  

public class Exercise1 {
    public static void main(String[] args) {
        Student2 obj = new Student2("Aaryan ", 46, "Computer ");
        obj.studentDetail();

        Student2 Detail = new Student2("Alok ", 50, "Computer ");
        Detail.studentDetail();

    }

}

class Student2 {
    String name;
    int rollNo;
    String branchField;

    Student2(String name, int rollNo, String branchField) {
        this.name = name;
        this.rollNo = rollNo;
        this.branchField = branchField;
    }

    void studentDetail() {
        System.out.print("\nName of student: " + name + "\n RollNo.: " + rollNo + "\n BranchField: " + branchField);
    }
}
