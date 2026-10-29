
class Parent {

    void display() {
        System.out.println("Inside Parent display1");
    }

    void display2() {
        System.out.println("Inside Parent display2");
    }
}

class Child1 extends Parent {

    @Override
    void display() {
        System.out.println("Inside Parent display 3");

    }

    @Override
    void display2() {
        System.out.println("Inside Parent display4");
    }
}

class Child2 extends Parent {

}
