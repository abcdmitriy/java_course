public class InstanceOfExample {
    public static void main(String[] args) {
        class Animal {}
        class Dog extends Animal {}

        Animal dog = new Dog();
        Animal none = null;

        System.out.println(dog instanceof Dog);
        System.out.println(dog instanceof Animal);
        System.out.println(none instanceof Animal);
        System.out.println(none instanceof Dog);
    }
}