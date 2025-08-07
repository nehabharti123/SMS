package Sms;
import java.util.List;

public class School {
    private  List<Teacher> teachers;
    private  List<Student> students;
    private  static int totalMoneyearned;
    private  static int totalMoneySpent;




    public School(List<Teacher>teachers, List<Student>students){
        this.teachers = teachers;
        this.students = students;
        totalMoneyearned =0;
        totalMoneySpent =0;


    }
    public List<Teacher> getTeachers() {
        return teachers;
    }
    public void addteacher(Teacher teacher){
        teachers.add(teacher);
    }

    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    public static void updateTotalMoneySpent(int MoneySpent) {
        totalMoneyearned -= MoneySpent;
    }

    public int getTotalMoneyearned() {
        return totalMoneyearned;
    }

    public static void updateTotalMoneyearned(int Moneyearned) {
        totalMoneyearned += Moneyearned;
    }

    public List<Student> getStudents() {
        return students;
    }
    public void addStudent(Student student){
        students.add(student);


    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
