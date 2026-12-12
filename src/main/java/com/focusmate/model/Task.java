package com.focusmate.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Task {
    private final UUID id;
    private String title;
    private int focusCount;
    private TaskStatus status;
    private Priority priority;
    private LocalDateTime createdAt;

    public Task(String taskTitle,TaskStatus status,Priority priority){
        //标题，状态，优先级
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = status;
        this.priority = priority;

    }

    public Task(String taskTitle,LocalDateTime createdAt){
        //默认构造：标题
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = TaskStatus.TODO;
        this.priority = Priority.MEDIUM;
        this.createdAt = createdAt;
    }

    public Task(UUID id,String taskTitle,TaskStatus status,Priority priority,int count,LocalDateTime createdAt){
        //id,标题，状态，优先级，专注计数
        this.id = id;
        this.title = taskTitle;
        this.status = status;
        this.priority = priority;
        this.focusCount = count;
        this.createdAt = createdAt;
    }

    public Task(String taskTitle,Priority priority,LocalDateTime createdAt){
        //标题，优先级
        id = UUID.randomUUID();
        title = taskTitle;
        this.status = TaskStatus.TODO;
        this.priority = priority;
        this.createdAt = createdAt;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setStatus(TaskStatus status) { this.status = status; }

    public void setPriority(Priority priority) { this.priority = priority; }

    public void setTitle(String title){ this.title = title; }

    public void incrementFocusCount() { this.focusCount++; }

    public void incrementFocusCount(int count) { this.focusCount+=count; }

    @Override
    public String toString(){
        String safeTitle = title.replace("|","、");
        return String.format(
                "%s|%s|%s|%s|%d|%s",
                id.toString(), safeTitle,
                status.name(), priority.name(), //枚举.name()可以输出String类型的【常量名】
                focusCount,createdAt.toString());
        //id,状态，任务标题，优先级:%s，被专注次数
    }
}


