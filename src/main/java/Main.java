import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int countStudents = Integer.parseInt(sc.nextLine());
        List<Student> students = new ArrayList<>();

        while (countStudents > 0) {
            countStudents--;
            List<String> studentInfo = Arrays.asList(sc.nextLine().split("\\s+"));
            Student student = new Student(studentInfo.get(0), studentInfo.get(1), Double.parseDouble(studentInfo.get(2)));
            students.add(student);
        }
        printOrderedStudents(students);
    }

    public static void printOrderedStudents(List<Student> students){
        students.sort(Comparator.comparing(Student::getGrade).reversed());
        for (Student s:students){
            System.out.println(s.toString());
        }
    }
}
