public class MATH {
    public static void main(String[] args) {
        System.out.println(Math.abs(-9));

        System.out.println(Math.ceil(12.3));
        //向上取整

        System.out.println(Math.ceil(-12.3));
        //ceil 向上取整是向数轴正方向取整

        System.out.println("--------------------");

        System.out.println(Math.floor(12.3)); //12
        System.out.println(Math.floor(-12.3)); // -13
        //向下取整 floor

        System.out.println("-------------------");

        //round 四舍五入
        System.out.println(Math.round(12.3));// 12
        System.out.println(Math.round(12.6)); // 13

        System.out.println("--------------");
        System.out.println(Math.min(123, 222));
        System.out.println(Math.max(123, 555));
        //底层是三次运算符

        System.out.println("-----------------");
        //幂

        System.out.println(Math.pow(2, 3));

        System.out.println("------------------");

        //开根号

        System.out.println(Math.sqrt(4));// 2
        System.out.println(Math.cbrt(8)); // 2

        System.out.println("--------------");

        System.out.println(Math.floor((Math.random() * 100) + 1));
    }
}
