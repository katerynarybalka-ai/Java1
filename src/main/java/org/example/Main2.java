package org.example;

import animals.Animal;
import animals.Cat;
import animals.Dog;

public class Main2 {

    static void main() {

        Animal vterAnimal = new Animal("pets", 5);
        vterAnimal.printInfo();
        vterAnimal.makeSound();


        Cat vterCat1 = new Cat("Barsik", 8, true);

        vterCat1.printInfo();
        vterCat1.makeSound();

        Cat vterCat2 = new Cat("Melisa", 3, true);

        vterCat2.printInfo();
        vterCat2.makeSound();


        Dog vterDog1 = new Dog("Rex", 5, "Buldog");
        vterDog1.printInfo();
        vterDog1.fetch();
        vterDog1.makeSound();

        Dog vterDog2 = new Dog("Reya", 6, "Akita");
        vterDog2.printInfo();
        vterDog2.fetch();
        vterDog2.makeSound();

        Animal[] animals = {vterCat1, vterCat2, vterDog1, vterDog2};

        for (Animal animal : animals) {
            animal.printInfo();
            animal.makeSound();
        }

    }
}

