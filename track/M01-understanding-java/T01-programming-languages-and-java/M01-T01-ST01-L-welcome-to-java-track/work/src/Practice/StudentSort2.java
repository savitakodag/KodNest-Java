
class StudentSort2 implements Comparable<StudentSort2> {

    int roll;
    String name;
    double marks;

    public StudentSort2(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

//    // @Override
//     public int compareTo(StudentSort obj) {
//         if (this.roll > obj.roll) {
//             return 1;
//         } else if (this.roll < obj.roll) {
//             return -1;
//         } else {
//             return 0;
//         }
//     }
    @Override
    public int compareTo(StudentSort2 obj1, StudentSort2 obj2) {
        return obj1.roll - obj2.roll;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}
