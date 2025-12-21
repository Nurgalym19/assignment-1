public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Serzhan", "St01", "CS");
        students[1] = new Student("Aldyar", "St02", "SE");
        students[2] = new Student("Salim", "St03", "BDA");
        students[3] = new Student("Nurgalym", "St04", "CS");
        students[4] = new Student("Beka", "St05", "SE");

        students[0].updateGPA(3.6);
        students[0].addCredits(90);

        students[1].updateGPA(3.2);
        students[1].addCredits(80);

        students[2].updateGPA(3.9);
        students[2].addCredits(100);

        students[3].updateGPA(2.9);
        students[3].addCredits(70);

        students[4].updateGPA(3.6);
        students[4].addCredits(85);

        for (int i=0; i< students.length;i++){
            System.out.println(students[i]);
        }

        Course course = new Course(" Java", "Aidana Aidynkyzy", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());

        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i=0;i<arr.length;i++){
            Student s=arr[i];
            if (s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i=0;i<arr.length;i++){
            Student s=arr[i];
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
       for (int i=0; i<arr.length;i++){
           Student s=arr[i];
            sum += s.getCredits();
        }
        return sum;
    }
}

