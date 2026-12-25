class Dog {
    public void bark() {
        System.out.println("Barking...");
    }
}

class Cat extends Dog {
    public void bark() {
        System.out.println("Meowing...");
    }
}

public class OverridingExample {
    public static void main(String[] args) {
        Dog d = new Cat();
        d.bark();
    }
}
