public class zhishu {
    public static void main(String[] args) {

        System.out.println(check(1));
        System.out.println(check(2));
        System.out.println(check(16678));

    }
    public static boolean check(int a){
        if (a < 2){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(a); i++) {
            if (a % i == 0){
                return false;
            }
        }

        return true;
    }
}
