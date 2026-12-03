package animals;

public class Cat2 extends Animal {

    public Cat2(String name, int age, boolean isInDoor) {
        this.name = name;
        this.setAge(age);
    }

    public void makeSound() {
        System.out.println("Meow");
    }


}
