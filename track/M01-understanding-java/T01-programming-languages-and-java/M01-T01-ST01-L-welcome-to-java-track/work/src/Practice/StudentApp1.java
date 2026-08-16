
class StudentApp1 {

    public static void main(String[] args) {

        Student1 s1 = new Student1();
        s1.input("sanu", 19, 4.2);
        s1.display();
    }
}

public class Student1 {

    String name;
    int age;
    double height;

    public void intput(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }
}
