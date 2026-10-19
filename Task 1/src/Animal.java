package ua.opnu.list;

abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    abstract String makeSound();
    public static void main(String[] args) {
        Dog dog = new Dog("Шарік");
        Cat cat = new Cat("Персік");
        System.out.println(dog.getName() + " каже: " + dog.makeSound() + "\n"+ cat.getName() + " каже: " + cat.makeSound());
    }
}
class Dog extends Animal {
    public Dog(String name) { super(name); }
    @Override
    public String makeSound () { return "Гав"; }
}
class Cat extends Animal {
    public Cat(String name) { super(name); }
    @Override
    public String makeSound () {return "Мяу";}
}