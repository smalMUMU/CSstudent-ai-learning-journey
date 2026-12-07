package a18jiekouc;

public class baskateBallStudy extends Sport{
    public baskateBallStudy() {
    }

    public baskateBallStudy(String name, int age) {
        super(name, age);
    }

    @Override
    public void study() {
        System.out.println("学习篮球");
    }
}
