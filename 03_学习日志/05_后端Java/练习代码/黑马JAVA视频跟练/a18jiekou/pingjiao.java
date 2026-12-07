package a18jiekou;

public class pingjiao extends Person implements English{
    public pingjiao(){

    }
    public pingjiao(String name, int age){
        super(name, age);
    }
    @Override
    public void ball() {
        System.out.println("教学乒乓球");
    }
}
