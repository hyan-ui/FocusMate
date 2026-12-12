package com.focusmate.service;

import com.focusmate.exception.StorageException;
import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;
import com.focusmate.storage.FileTaskStorage;

import java.io.IOException;
import java.util.*;

public class TaskService {

    private final List<Task> tasks;
    private final FileTaskStorage storage;

    public TaskService(){
        this.storage = new FileTaskStorage();
        try{
            this.tasks = storage.loadTasks();

        }catch(IOException e){
            throw new StorageException("任务列表初始化失败，无法读取",e);
        }
    }

    public TaskService(FileTaskStorage storage){
        this.storage = storage;
        try{
            this.tasks = storage.loadTasks();

        }catch(IOException e){
            throw new StorageException("任务列表初始化失败，无法读取",e);
        }
    }

    public void addTask(Task task){
        tasks.add(task);
        saveToFile();
    }

    public void addTask(Task... tasks){
        for (Task t:tasks){
            this.tasks.add(t);
        }
        saveToFile();
    }

    public void delTask(UUID id){
        tasks.removeIf( t -> t.getId().equals(id));
        //这里不能用for【正序】遍历然后List.remove()删除，因为list长度会因为元素被删除而改变长度和元素下标
        //如果用普通for【正序】，就会漏删
        //用foreach会报ConcurrentModificationException（并发修改异常）
        //这是由于foreach底层逻辑用了迭代器导致的
        //remove删除元素会导致迭代器内部计数与list实际计数对不上而抛异常
        //想用for + if + remove只能用普通for【倒序】遍历
        saveToFile();
    }


    public void completeTask(UUID id){
        for (Task t:tasks){
            if (t.getId().equals(id)){
                t.setStatus(TaskStatus.DONE);
                saveToFile();
                break;
            }
        }
    }

    public List<Task> getAllTask(){
        return new ArrayList<>(this.tasks);
    }

    //stream -> 声明式编程
    //Stream 是一个没有具体存储实体的抽象视图，它依托于已有的数据源（无论是数组、集合、映射还是文件），把数据拉取过来进行处理
    //可以看做一个单向的流水管道，不作为数据结构储存数据
    //对流的任何操作都不会对数据源产生影响（在lambda里的操作除外）

    public int getTotalFocusCount(){
        return tasks.stream().mapToInt(task -> task.getFocusCount()).sum();
        //流的所有操作要基于stream()方法创建的流，这个方法来自Collection接口
        //流的操作可以分为两种，【中间操作】和【终端操作】
        //【中间操作】：filter过滤 map转化 sorted排序 etc
        //【终端操作】：sum求和 forEach遍历 toList装入列表 etc
    }

    public List<Task> getHighPRIPendingTask(){
        return tasks.stream().filter( Task -> Task.getStatus() == TaskStatus.TODO )
                .filter(Task -> Task.getPriority() == Priority.HIGH).toList();
        //【中间操作】中间操作是惰性的。如果你写了 filter，但没写【终端操作】，这行代码连跑都不会跑
        // filter(),mapToInt()这些方法返回的依然是一个 Stream -> 可以[链式调用]
        //【终端操作】流水线的最后一步，触发所有操作[真正执行]，终端操作后不可再操作该流
    }

    public Optional<Task> getTopFocusTask(){
        return tasks.stream().max(Comparator.comparingInt(task -> task.getFocusCount()));
        //Optional类是一个防止空指针的类型，值不可变，最佳实践是作为方法的返回值
        //当流里没有任何元素时，max() 不会返回 null，而是返回 Optional.empty()
        //这是一个真实存在的 Optional 对象，只是这个对象里面的 value 属性是 null
        //主要是ifPresent()非空执行lambda orElse()为空返回值 orElseThrow()为空抛错误

        //Comparator是比较器接口，它的作用就是定义两个对象怎么比大小，对应不同的静态方法接收字段
    }

    public void saveToFile(){
        try{
            storage.saveTasks(tasks);
        }catch (IOException e){
            throw new StorageException("文件存储错误 错误:",e);
        }
    }

    //public void clear(){ tasks.clear(); }
}
