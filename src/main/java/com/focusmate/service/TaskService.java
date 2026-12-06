package com.focusmate.service;

import com.focusmate.exception.StorageException;
import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;
import com.focusmate.storage.FileTaskStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

    public void addTask(Task task){
        tasks.add(task);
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

    public void saveToFile(){
        try{
            storage.saveTasks(tasks);
        }catch (IOException e){
            throw new StorageException("文件存储错误",e);
        }
    }
}
