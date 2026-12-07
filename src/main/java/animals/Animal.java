package animals;

public class Animal {


    public String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;

    }

    public Animal() {
    }

    public void setAge(int age) {
        if (age <= 0) {

            this.age = 1;
            return;
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void makeSound() {
        System.out.println("Some sound");
    }

    public void printInfo() {
        System.out.println("My name is " + name + " I am " + age);
    }

}