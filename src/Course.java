
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        }
    }
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i=0; i<students.length;i++){
            Student s = students[i];

            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        if (count == 0){
            return 0;
        }
        return sum/count;
    }
    public Student highestCreditStudent() {
        Student top = null;
        for (int i=0; i<students.length;i++){
            Student s = students[i];

            if (s != null) {
                if (top == null || s.getCredits() > top.getCredits()) {
                    top = s;
                }
            }
        }
        return top;
    }
    public String toString() {
        return "Course{" + "courseName='" + courseName + '\'' + ", instructor='" + instructor + '\'' + '}';
    }
}
