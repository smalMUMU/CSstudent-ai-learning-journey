import com.itheima.ui.GameJFrame;
import com.itheima.ui.LoginJFrame;
import com.itheima.ui.RegisterJFrame;

public class App {
    public static void main(String[] args) {
        //表示程序的主入口
        //想开启哪一个界面就创建哪一个对象

        new LoginJFrame();

        new RegisterJFrame();

        new GameJFrame();
    }
}
