public class Program6 {
    static void show(long a, long b) {
        System.out.println("long version");
    }

    static void show(double a, double b) {
        System.out.println("double version");
    }

    static void show(char a, char b) {
        System.out.println("char version");
    }

    public static void main(String[] args) {
        show(5, 5); // int,int -> widened to long
        show(5, 5.5); // int,double -> widened to double
        show('A', 'B'); // exact match -> char
        show('A', 5); // char,int -> both widened to long
    }
}
