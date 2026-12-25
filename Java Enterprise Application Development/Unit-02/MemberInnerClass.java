public class MemberInnerClass {
    int number = 100;

    public class InnerClass {
        void display() {
            System.out.println("Inner class is invoked: "+ number);
        }
    }

    void main(String...a) {
        MemberInnerClass outer = new MemberInnerClass();
        MemberInnerClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
