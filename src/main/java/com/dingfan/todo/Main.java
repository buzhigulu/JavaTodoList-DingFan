package com.dingfan.todo;

/**
 * 简易待办事项管理器
 * @author 丁凡
 * @version 1.0
 修改版
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("程序启动于：" + java.time.LocalDateTime.now());
        System.out.println("丁凡的简易待办事项管理器 v1.0");
        // 模拟待办列表
        String[] todoList = {"学习 Git 基础", "编写 Java 代码", "提交项目到本地 Git 仓库"};
        for (int i = 0; i < todoList.length; i++) {
            System.out.println((i+1) + ". " + todoList[i]);
        }
    }
}
