public class TestAnimal {
    public static void main(String[] args) {
        Ragdoll rd = new Ragdoll();
        rd.eat();
        rd.catchMouse();
        rd.drink();

        Husky h = new Husky();
        h.breakHome();
        h.drink();
        h.eat();
        h.lookHome();

        LiHua l = new LiHua();
        l.catchMouse();
        l.drink();
        l.eat();

        Teddy t = new Teddy();
        t.touch();
        t.drink();
        t.eat();
        t.lookHome();
    }
}
