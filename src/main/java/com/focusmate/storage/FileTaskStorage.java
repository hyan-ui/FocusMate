package com.focusmate.storage;

import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FileTaskStorage {
    private Path filePath;
    //Path[接口]类型 一个【地址对象】，储存一个文件路径
    //Paths 一个工具类 .get()方法: 用于生成Path对象(Path是接口，不能new)

    public FileTaskStorage(){
        this.filePath = Paths.get("data", "tasks.csv");
    }

    public FileTaskStorage(Path filePath){
        this.filePath = filePath;
    }

    public void saveTasks(List<Task> tasks) throws IOException{
        ArrayList<String> strLineTasks = new ArrayList<>();
        for (Task t:tasks){
            strLineTasks.add(t.toString());
        }


        if (filePath.getParent() != null) {
            Files.createDirectories(filePath.getParent());
        }
        //Files类的静态方法createDirectories()用于创建文件夹，通过输入一个相对路径来确定是否存在该文件夹
        //如果不存在，就创建对应文件
        //比createDirectory()更好的是，如果该路径父路径文件夹不存在 会把一路上缺失的父文件夹全建出来
        //filePath的getParent()方法返回对应的父文件夹data

        Files.write(filePath,strLineTasks);
        //将strLineTasks列表对应的String写入filePath对应路径的文件
    }

    public List<Task> loadTasks() throws IOException{
        List<Task>tasks = new ArrayList<>();

        if (!Files.exists(filePath)){ return tasks; }
        //exists()方法返回bool，判断文件是否为空。


        List<String>lines = Files.readAllLines(filePath);
        for (String text:lines){
            String[] part = text.split("\\|");
            //split()方法接受一个String类的【正则表达式】，在正则表达式中，{|}是特殊字符，代表[或]
            //所以需要{\}转义
            //但在java语言内，[\]也是转义符，而java内没有{|}的转义
            //最终要套上2层转义符，把[\]转为字符串的“\”

            Task task = null;
            try {
                UUID id = UUID.fromString(part[0]);
                String title = part[1];
                TaskStatus status = TaskStatus.valueOf(part[2]);
                Priority priority = Priority.valueOf(part[3]);
                int count = Integer.parseInt(part[4]);
                LocalDateTime createAt = LocalDateTime.parse(part[5]);

                task = new Task(id,title,status,priority,count,createAt);
            } catch (Exception e) {
                System.err.println("数据损坏，跳过该行：" + text);
                continue;
            }
            tasks.add(task);
        }

        return tasks;
    }

}