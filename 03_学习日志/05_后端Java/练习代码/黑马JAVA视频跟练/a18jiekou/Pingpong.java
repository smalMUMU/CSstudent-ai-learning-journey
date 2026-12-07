package a18jiekou;

public class Pingpong extends Person implements English{
    public Pingpong(){

    }
    public Pingpong(String name, int age){
        super(name, age);
    }
    @Override
    public void ball() {
        System.out.println("学打乒乓球");
    }
}
