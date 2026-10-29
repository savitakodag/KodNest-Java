
public class Developer {

    void work() {
        System.out.println("developer working");
    }

    void project() {
        System.out.println("developer doing project");
    }

    public static void main(String[] args) {
        JavaDeveloper jd = new JavaDeveloper();
        accessMethods(jd);
        PythonDeveloper pd = new PythonDeveloper();
        accessMethods(pd);
    }

    public static void accessMethods(Developer dev) {
        dev.work();
        dev.project();
    }
}

class JavaDeveloper extends Developer {

    @Override
    void work() {
        System.out.println("developer working");
    }

    @Override
    void project() {
        System.out.println("developer doing project");
    }
}

class PythonDeveloper extends Developer {

    @Override
    void work() {
        System.out.println("developer working");
    }

    @Override
    void project() {
        System.out.println("developer doing project");
    }
}


