package animal;

// animal class with attributes name and food

public class Animal {
    private String name;// name
    private String food;//food

    public Animal(String name) { // animal class constructor
        this.name = name;
    }

    public String sound() {// sound method
        return null;
    }

    public void setFood(String food) { //SertFood() method
        this.food = food;
    }

    public String getFood(){
        return this.food;
    }

    public String toString() {
        return name.concat(" says ").concat(sound().concat(" and eats ").concat(food));
    }
}

class Dog extends Animal { // Dog class that extends animal super class
    public Dog(String name) {
        super(name);
    }
    public String sound() {
        return "Woof";
    }
}

class Cat extends Animal { // cat class that extends animal super class
    public Cat(String name) {
        super(name);
    }
    public String sound() {
        return "Meow";
    }
}

class Cow extends Animal {
    public Cow(String name) {
        super(name);
    }
    public String sound() {
        return "Moo";
    }
}

