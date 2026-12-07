package a16jiekou;

public class TestAnimal {
    public static void main(String[] args){
        Frog f = new Frog("小蛙", 1);
        System.out.println(f.getName() + ", " + f.getAge());
        f.eat();
        f.swim();

        Rabbit r = new Rabbit("小兔", 3);
        System.out.println(r.getName() + ", " + r.getAge());
        r.eat();
    }
}
