abstract class Animal {

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating");
    }

}
class Dog extends Animal {

    void sound() {
        System.out.println("Dog is barking");
    }

}
class Cat extends Animal {

    void sound() {
        System.out.println("Cat is meowing");
    }

}
class AbstractClass{

    public static void main(String[] args) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.sound();
        c.sound();
        d.eat();

    }
}
