package a18jiekouc;

public class PingPongSporter extends Sport implements English {
    public PingPongSporter() {
    }

    public PingPongSporter(String name, int age) {
        super(name, age);
    }

    @Override
    public void speakEnglish() {
        System.out.println("说英语");
    }

    @Override
    public void study() {
        System.out.println("学习乒乓球");
    }
}
