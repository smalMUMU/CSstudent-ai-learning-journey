package com.itheima.ui;

import javax.swing.*;

public class RegisterJFrame extends JFrame {
    //注册相关逻辑
    public RegisterJFrame(){
        this.setSize(488, 500);
        //设置界面标题
        this.setTitle("奶娃拼图注册界面 v1.0");
        //设置标题界面的置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置默认关闭方法
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        this.setVisible(true);
    }
}
