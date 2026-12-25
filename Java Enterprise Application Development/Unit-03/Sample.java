class SampleClass {
    static{
        System.out.println("Hello Static!!");
    }
    public static void main(String...args) {
        try {
            Class.forName("Class");
        }
        catch (ClassNotFoundException e) {
            System.out.println("Invalid Class");
        }
    }
}