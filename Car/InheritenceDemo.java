package java_essentials.Car;

public class InheritenceDemo{
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);

        dog.speak();
        cat.speak();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);

        Plant plant = new Plant();
        plant.photosynthesize();
        System.out.println(plant.isAlive);
    }
}
