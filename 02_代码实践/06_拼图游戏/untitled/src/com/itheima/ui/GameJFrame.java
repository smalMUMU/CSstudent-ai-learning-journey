package com.itheima.ui;

import javax.swing.*;

public class GameJFrame extends JFrame {
    //和游戏相关逻辑
    public GameJFrame(){
        //初始化界面
        //这里黑马教学了一个快捷键操作就是 ctrl + alt + m,可以快捷的单独圈出建立一个方法
        initJFrame();

        //初始化菜单
        initJMenuBar();

        //初始化图片
        initImage();


        //设置界面显示问题
        this.setVisible(true);
    }

    //初始化图片的方法
    private void initImage() {
        //创建一个图片ImageIcon对象
        ImageIcon icon = new ImageIcon("F:\\GitMUMU\\02_代码实践\\06_拼图游戏\\untitled\\comfyUI图片\\Pro_00004_.png");
        //创建一个JLabel的对象（管理容器）
        JLabel jLabel = new JLabel(icon);
        //把管理容器添加到界面中
        this.add(jLabel);
    }

    private void initJMenuBar() {
    /*下面的菜单是直接跟着黑马敲出来的选择，因为这些语法我都不清楚
    现在来说一下我对这个语法的总结第一个就是
    JMenubar 到 JMenu 到 JMenuItem 这种包含递归关系
    添加的话可以直接调用add方法调用添加
    比较简单，原本我还以为会像设置标题那样给这个菜单也确定好位置方便使用，看来不是这样的

     */

        //初始化菜单
        //创建整个菜单对象
        JMenuBar jMenuBar = new JMenuBar();

        //创建菜单上面的两个选项
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");

        //创建选项下面的条目对象
        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem reLoginItem = new JMenuItem("重新登录");
        JMenuItem closeItem = new JMenuItem("关闭游戏");

        JMenuItem accountItem = new JMenuItem("公众号");

        //将每一个选项下面的条目添加到对应选项中
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(closeItem);

        aboutJMenu.add(accountItem);

        //将菜单里面的每一个选项添加到主菜单中
        jMenuBar.add(functionJMenu);

        jMenuBar.add(aboutJMenu);

        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }

    private void initJFrame() {
        //设置界面的宽和高
        this.setSize(1080, 900);
        //设置界面标题
        this.setTitle("奶娃拼图单机版 v1.0");
        //设置标题界面的置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置默认关闭方法
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //这里选择的是方法3，可以直接输入数字3，但是为了代码的阅读性，选择使用这种写法，第三种方法的意思就是关闭任意一个窗口就终结虚拟机运行
    }
}
