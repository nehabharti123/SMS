package Sms;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Teacher lizzay = new Teacher(1, "Lizzay", 500);
        Teacher mellisa = new Teacher(2, "Mellisa", 700);
        Teacher vanderhorn = new Teacher(3, "Vanderhorn", 900);

        List<Teacher> teacherList = new ArrayList<>();
        teacherList.add(lizzay);
        teacherList.add(mellisa);
        teacherList.add(vanderhorn);

        Student tamasha = new Student(1, "Tamasha", 4);
        Student rakeshith = new Student(2, "Rakeshith", 4);
        Student rabbi = new Student(3, "Rabbi", 4);

        List<Student> studentList = new ArrayList<>();
        studentList.add(tamasha);
        studentList.add(rabbi);
        studentList.add(rakeshith);

        School gha = new School(teacherList, studentList);
        tamasha.payFees(5000);
        rakeshith.payFees(6000);
        rabbi.payFees(4000);
        System.out.println("gha has earned $"+ gha.getTotalMoneyearned());
        System.out.println("-----Making  School pay salary------");
        lizzay.recieveSalary(lizzay.getSalary());
        System.out.println("gha has spent for salary " + lizzay.getSalary() + "and now has $"+ gha.getTotalMoneyearned());
         mellisa.recieveSalary((mellisa.getSalary()));
        System.out.println("gha has spent for salary" + mellisa.getSalary() + "and has now $ " + gha.getTotalMoneyearned());
    }
}
