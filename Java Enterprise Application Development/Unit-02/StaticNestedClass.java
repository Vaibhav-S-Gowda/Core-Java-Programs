public class StaticNestedClass {
    static int staticOuterValue = 20;

    static class StaticInnerClass {
        void display() {
            System.out.println("Static Inner Class: " + staticOuterValue);
        }
    }

    public static void main(String...a) {
        StaticNestedClass.StaticInnerClass nested = new StaticNestedClass.StaticInnerClass();
        nested.display();
    }
}
