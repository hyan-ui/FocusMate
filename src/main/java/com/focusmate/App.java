package com.focusmate;

import com.focusmate.exception.StorageException;
import com.focusmate.ui.ConsoleUI;

public class App {
    //装配各层、启动 UI
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();

        try {
            ui.run();
        } catch (StorageException e) {
            System.err.println("错误：" + e.getMessage());
            System.err.println("请检查 data 文件夹是否被占用，或者硬盘空间是否已满。");
            // 可以选择在这里退出，或者提供重试机制
        } catch (Exception e) {
            // 兜底处理
            System.out.println("系统发生未知错误（爆了），程序即将退出。\n" +
                    "错误消息："+ e );
            // 如果是开发阶段，可以在这里打印 e.printStackTrace() 方便找 Bug
        }

    }
}
