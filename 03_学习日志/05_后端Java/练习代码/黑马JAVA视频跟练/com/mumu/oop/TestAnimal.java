package com.mumu.oop;

public class TestAnimal {
    public static void main(String[] args){
        frog f = new frog("小蛙", 1);
        System.out.println(f.getAge() + ", " + f.getName());
        f.drink();
        f.eat();

        Dog dog = new Dog("小狗", 3);
        System.out.println(dog.getAge() + ", " + dog.getName());
        dog.drink();
        dog.eat();
    }
}
