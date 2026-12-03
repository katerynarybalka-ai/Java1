package animals;

public class Dog2 extends Animal {
    public Dog2(String name, int age, String breed) {
        this.name = name;
        this.setAge(age);
    }

    public void fetch() {
        System.out.println(name + " brings a stick");
    }

    public void makeSound() {
        System.out.println("Woof!");
    }
}
