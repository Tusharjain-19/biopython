class Complex {
    double real, imag;
    final double PI = 3.14; // final constant

    Complex(double real, double imag) {
        this.real = real; // 'this' resolves name conflict
        this.imag = imag;
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }

    Complex add(double r, double i) {
        return new Complex(this.real + r, this.imag + i);
    }

    static void swap(Complex a, Complex b) {
        double t = a.real; a.real = b.real; b.real = t;
        t = a.imag; a.imag = b.imag; b.imag = t;
    }

    static void swap(int a, int b) {
        int t = a; a = b; b = t;
    }

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}

public class Program2 {
    public static void main(String[] args) {
        Complex c1 = new Complex(2, 3);
        Complex c2 = new Complex(4, 5);
        System.out.print("c1 + c2 = ");
        c1.add(c2).display();
        System.out.print("c1 + (1, 1) = ");
        c1.add(1, 1).display();
        Complex.swap(c1, c2); // objects: changes are visible
        System.out.print("After object swap c1 = ");
        c1.display();
        System.out.print("After object swap c2 = ");
        c2.display();
        int x = 10, y = 20;
        Complex.swap(x, y); // primitives: copies are swapped, originals unchanged
        System.out.println("After int swap x = " + x + ", y = " + y);
        System.out.println("Factorial of 5 = " + Complex.factorial(5));
        System.out.println("Final constant PI = " + c1.PI);
    }
}
