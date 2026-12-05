public class TestAAnimal {
    public static void main(String[] args) {
        Animal01 a = new Dog01();
        Animal01 b = new Cat01();

        a.eat();
        b.eat();

        /*
        Dog01 d = (Dog01) a;
        Cat01 c = (Cat01) b;

        d.lookHome();
        c.catchMouse();

         */

        /*
        if (a instanceof Dog01){
            Dog01 d = (Dog01) a;
            d.lookHome();
        }else if (a instanceof Cat01){
            Cat01 c = (Cat01) a;
        }else{
            System.out.println("没有这个类型，无法转换！！！");
        }
        这里又教学了一个instanceof来判断能不能正确转换类型，可以使用if判断来避免类型转换抛出异常
         */

        //这里有教学了一个兼并代码的特性
        if (a instanceof Dog01 d){
            d.lookHome();
        }else if (a instanceof Cat01 c){
            c.catchMouse();
        }else{
            System.out.println("没有这个类型转换异常！！！");
        }

        //简单来说就是在转换代码类型的后面加上转换的对象命名就ok
    }
}

//通过这个简单的例子我熟悉了一下重写方法的@Override的过程
//也了解了多态的弊端就是如果没有重写过的方法在多态情况下是无法调用的，所以要使用和数据类型差不多的强制转换操作
//但是要注意只能在继承范围内进行选择性转换强转，不然回报错

class Animal01{
    public void eat(){
        System.out.println("动物在吃东西");
    }
}

class Dog01 extends Animal01{
    @Override
    public void eat(){
        System.out.println("狗在吃骨头");
    }

    public void lookHome(){
        System.out.println("狗在看家");
    }
}

class Cat01 extends Animal01{
    @Override
    public void eat(){
        System.out.println("猫在吃小鱼干");
    }

    public void catchMouse(){
        System.out.println("猫在抓老鼠");
    }
}
