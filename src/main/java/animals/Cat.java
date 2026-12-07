package animals;

public class Cat extends Animal {

    public Cat(String name, int age, boolean isInDoor) {
        super(name, age);
    }

    public void makeSound() {
        System.out.println("Meow");
    }


}

