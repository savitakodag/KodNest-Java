public class Student {

    String name;
    int age;
    double height;

    void input(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Height: " + height);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.input("Savita", 22, 5.5);
        s.display();
    }
}
