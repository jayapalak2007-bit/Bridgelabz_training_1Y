package Com.School.Main;

import Com.School.Data.Student;
import Com.School.util.Analyzer;

public class MainClass {
    public static void main(String[] args){

        Student s = new Student("Janvi Dixit",80,85,90);

        Analyzer a = new Analyzer();

        double avg = a.calculateAverage(s);

        String grade = a.findGrade(avg);

        System.out.println(s);
        System.out.println("Average: "+avg);
        System.out.println("Grade: "+grade);
    }
}
