package animals;

public class Dog1 extends Animal {
    public Dog1(String name, int age, String breed) {
        super(name, age);
    }

    public void fetch() {
        System.out.println(name + " brings a stick");
    }

    public void makeSound() {
        System.out.println("Woof!");
    }
}