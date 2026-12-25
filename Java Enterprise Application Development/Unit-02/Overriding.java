class Car {
    Car() {
        System.out.println("First Car");
    }
}

class Hello {
    Hello() {
        System.out.println("BMW");
    }
    static Hello fun() {
        Car a = new Car();
        return null;
    }
}

public class Overriding {
    public static void main(String[] args) {
        Hello h = Hello.fun();
    }
}
