import java.util.ArrayList;
import java.util.List;

public class Student {
    private String facultyNumber;
    private String name;
    private String specialty;
    private List<Double> grades;

    public Student(String facultyNumber, String name, String specialty, List<Double> grades) {
        this.facultyNumber = facultyNumber;
        this.name = name;
        this.specialty = specialty;
        this.grades = grades;
    }

    // Гетъри и Сетъри
    public String getFacultyNumber() { return facultyNumber; }
    public void setFacultyNumber(String facultyNumber) { this.facultyNumber = facultyNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public List<Double> getGrades() { return grades; }
    public void setGrades(List<Double> grades) { this.grades = grades; }

    // TODO: Трябва да сложа автоматичното изчисляване на GPA (Средната оценка)
    public double getGPA() {
        return 0.0;
    }
}