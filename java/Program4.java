class Animal {
    String name = "Animal";

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    String name = "Dog";

    void sound() {
        System.out.println("Dog barks");
    }
}

public class Program4 {
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name); // fields are NOT overridden -> Animal
        a.sound(); // methods are overridden -> Dog barks
        System.out.println(((Dog) a).name); // cast to Dog -> Dog
    }
}
