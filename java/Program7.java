class A {
    A(int x) {
        System.out.println("A constructor, x = " + x);
    }

    void show() {
        System.out.println("A.show()");
    }
}

class B extends A {
    B(int x) {
        super(x);
        // If super(x) is removed, Java inserts super() automatically.
        // A has no no-argument constructor, so we get a compile-time error:
        // "constructor A in class A cannot be applied to given types"
        System.out.println("B constructor");
    }
}

class C extends B {
    C(int x) {
        super(x);
        System.out.println("C constructor");
    }

    void show() {
        super.show();
        System.out.println("C.show()");
    }
}

public class Program7 {
    public static void main(String[] args) {
        C obj = new C(7);
        obj.show();
    }
}
