package lsp_examples;

public class BirdsExample {

    interface Bird {
        void makeSound();
    }

    interface Flyable {
        void fly();
    }

    static class Sparrow implements Bird, Flyable {
        @Override
        public void makeSound() {
            System.out.println("Воробей чирикает");
        }

        @Override
        public void fly() {
            System.out.println("Воробей летит");
        }
    }

    static class Penguin implements Bird {
        @Override
        public void makeSound() {
            System.out.println("Пингвин кричит");
        }
    }

    public static void letBirdMakeSound(Bird bird) {
        bird.makeSound();
    }

    public static void letBirdFly(Flyable bird) {
        bird.fly();
    }

    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();

        letBirdMakeSound(sparrow);
        letBirdMakeSound(penguin);

        letBirdFly(sparrow);
        // letBirdFly(penguin);  // Нельзя — Penguin не Flyable
    }
}