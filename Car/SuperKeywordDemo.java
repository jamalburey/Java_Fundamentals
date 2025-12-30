package java_essentials.Car;

public class SuperKeywordDemo {
    public static void main(String[] args) {
        Person person1 = new Person("Tom", "Riddle");
        Student student = new Student("Harry", "Potter", 3.25);
        Employee employee = new Employee("Rubeus", "Hagrid", 50000);

        person1.showName();
        student.showName();
        student.showGPA();
        employee.showSalary();
        employee.showName();
    }
}
