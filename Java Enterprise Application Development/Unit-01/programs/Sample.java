package programs;

class A{
    public void display() {
        System.out.println("display");
    }
}

public class Sample {
    public Sample hello(){
        System.out.println("hello() method got executed");
        return this;
    }

    @Override
    protected Object clone() {
        return this;
    }

    static void main() {
        int $3 = 10;
        System.out.println($3 + 5);

        System.out.println("main() method got executed");
        Sample obj = new Sample();
        System.out.println(obj.hello());
        System.out.println(obj.clone());

        A a = new A();
        a.display();
    }
}
