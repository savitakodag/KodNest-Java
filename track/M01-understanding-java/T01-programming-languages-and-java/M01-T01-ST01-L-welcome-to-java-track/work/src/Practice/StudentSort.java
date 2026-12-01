
class StudentSort implements Comparable<StudentSort> {

    int roll;
    String name;
    double marks;

    public StudentSort(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(StudentSort obj) {
        if (this.roll > obj.roll) {
            return 1;
        } else if (this.roll < obj.roll) {
            return -1;
        } else {
            return 0;
        }

    }
    //@Override
    // public int compareTo(StudentSort obj)
    //{
    //  return this.roll-obj.roll;
    //}

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}
