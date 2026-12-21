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

class Abstract{
    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
        d.eat();
    }
}