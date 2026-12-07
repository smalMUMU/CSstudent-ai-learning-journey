package a18jiekouc;

public class TestPerson {
    public static void main(String[] args){
        PingPongSporter ps = new PingPongSporter("小明", 16);
        System.out.println(ps.getName() + ", " + ps.getAge());
        ps.speakEnglish();
        ps.study();
    }
}
