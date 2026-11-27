package com.focusmate.model;

import java.util.UUID;

public class Task {
    private final UUID id;
    private String title;
    private int focusCount;
    private TaskStatus status;
    private Priority priority;

    public Task(String taskTitle,String status,String priority){
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = TaskStatus.valueOf(status);
        this.priority = Priority.valueOf(priority);

    }

    public Task(String taskTitle){
        //默认构造
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = TaskStatus.TODO;
        this.priority = Priority.MEDIUM;
    }

    public Task(UUID id,String taskTitle,TaskStatus status,Priority priority,int count){
        this.id = id;
        this.title = taskTitle;
        this.status = status;
        this.priority = priority;
        this.focusCount = count;
    }

    public Task(String taskTitle,Priority priority){
        //默认构造
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = TaskStatus.TODO;
        this.priority = priority;
    }

    public UUID getId() {
        return id;
    }

    public int getFocusCount() {
        return focusCount;
    }

    public Priority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return title;
    }

    public void setStatus(TaskStatus status) { this.status = status; }

    public void setPriority(Priority priority) { this.priority = priority; }

    public void setTitle(String title){ this.title = title; }

    public void incrementFocusCount() { this.focusCount++; }

    @Override
    public String toString(){
        return String.format(
                "%s|%s|%s|%s|%d",
                id.toString(), title,
                status.name(), priority.name(), //枚举.name()可以输出String类型的【常量名】
                focusCount);
        //id,状态，任务标题，优先级:%s，被专注次数
    }
}


