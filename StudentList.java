import java.util.ArrayList;

class Student {
    int age;
    String name;

    
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class StudentList {
    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("bhavya", 20));
        list.add(new Student("gaya", 21));
        list.add(new Student("we", 0));

        for (Student s : list) {
            System.out.println("Name: " + s.name + ", Age: " + s.age);
        }
    }
}
