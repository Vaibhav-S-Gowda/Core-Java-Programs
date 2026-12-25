package programs;
class AClass {
    public AClass() {
        System.out.println("A");
    }
    void  method() {
        System.out.println("method");
    }
}

class BClass extends AClass {
    int a;
    public BClass() {
        this.a = 10;
        System.out.println("B");
        super();
    }
}

class CClass extends BClass {
    public CClass() {
        System.out.println("C");
    }
}
public class InheritanceExperiment {
    public static void main(String[] args) {
        CClass c = new CClass();
        c.method();
        AClass a = new CClass();
        a.method();
    }
}
