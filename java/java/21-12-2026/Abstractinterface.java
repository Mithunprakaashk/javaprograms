interface Animal {

    void sound();

}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog is barking");
    }

}

class Abstractinterface{

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();

    }
}