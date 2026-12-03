package org.example;

import animals.Animal;
import animals.Cat1;
import animals.Cat2;
import animals.Dog1;
import animals.Dog2;

public class Main2 {

    static void main() {

        Animal vterAnimal = new Animal("pets", 5);
        vterAnimal.printInfo();
        vterAnimal.makeSound();


        Cat1 vterCat1 = new Cat1("Barsik", 8, true);

        vterCat1.printInfo();
        vterCat1.makeSound();

        Cat2 vterCat2 = new Cat2("Melisa", 3, true);

        vterCat2.printInfo();
        vterCat2.makeSound();


        Dog1 vterDog1 = new Dog1("Rex", 5, "Buldog");
        vterDog1.printInfo();
        vterDog1.fetch();
        vterDog1.makeSound();

        Dog2 vterDog2 = new Dog2("Reya", 6, "Akita");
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

