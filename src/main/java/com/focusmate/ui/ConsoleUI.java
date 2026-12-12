package com.focusmate.ui;

import com.focusmate.exception.InvalidDurationException;
import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.service.PomodoroService;
import com.focusmate.service.TaskService;
import com.focusmate.util.DurationValidator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class ConsoleUI {

    //这里是UI层，不应再向上抛出错误

    boolean running = true;
    TaskService ts = new TaskService();
    Scanner input = new Scanner(System.in);
    ConsoleTimeReporter reporter = new ConsoleTimeReporter();

    public void run(){

        while (running){
            printUI();
            System.out.print(Message.GET_CHOICE);
            int choice = input.nextInt();

            input.nextLine();

            switch (choice){
                case 1 -> taskMenu(ts);
                case 2 -> startPomodoro();
                case 0 -> {
                    System.out.println("Goodbye! user~");
                    running = false;
                }
            }

        }
    }

    //任务菜单
    private void taskMenu(TaskService ts){
        boolean flag = true;
        boolean flag2 = false;
        System.out.println(Message.TASK_MENU);
        while (flag) {
            if (flag2){
                System.out.println(Message.AGAIN_CHOICE);
            }
            System.out.print(Message.GET_CHOICE);
            int choice = input.nextInt();

            input.nextLine();

            switch (choice){
                case 1 -> {
                    System.out.println();
                    listAllTasks(ts);
                    System.out.println("请按回车键返回...");
                    input.nextLine();
                }
                case 2 -> addNewTask(ts);
                case 3 -> completeTaskUI();
                case 4 -> deleteTaskUI();
                case 5 -> {
                    showStatistics();
                    System.out.print("请按回车键返回...");
                    input.nextLine();
                }
                case 0 -> {
                    System.out.println(String.format(Message.EXIT_CURRENT_MENU,"任务"));
                    flag = false;
                }
                default -> {
                    System.out.println(Message.INPUT_CHOICE_ERROR);
                }
            }
            flag2 = true;
        }
    }
    //列出任务
    private void listAllTasks(TaskService ts){
        List<Task> tasks = ts.getAllTask();
        System.out.println(Message.TASK_LIST_HEADER);

        if (tasks.isEmpty()){
            System.out.println(Message.IF_TASKS_EMPTY);
            return;
        }

        int count = 0;
        for (Task t : tasks){
            System.out.println(String.format(Message.TASK_LIST_ITEM,
                    count+1,t.getStatus(),t.getTitle(),t.getPriority().getDesc()));
            count++;
        }
    }
    //添加任务
    private void addNewTask(TaskService ts){
        System.out.println("[添加任务]");
        String title,priority;
        System.out.print("请输入任务名:");
        title = input.nextLine();
        if (title.isEmpty()){
            System.out.println(Message.INPUT_EMPTY);
            return;
        }
        priority = askPriority();

        Task newTask = new Task(title,Priority.valueOf(priority), LocalDateTime.now());
        ts.addTask(newTask);
        System.out.println(String.format(Message.TASK_ADD_SUCCESS,title));
    }
    //完成任务
    private void completeTaskUI(){
        List<Task>tasks = ts.getAllTask();

        if (tasks.isEmpty()){
            System.out.println(Message.IF_TASKS_EMPTY);
            return;
        }

        System.out.println("【现存任务】");
        listAllTasks(ts);
        System.out.println("输入编号以[完成]任务（输入-1退出）");
        System.out.print("编号:");
        int numID = input.nextInt();
        input.nextLine();
        if (numID == -1){ return; }
        if (numID < 1 || numID > tasks.size()){
            System.out.println(String.format(Message.TASK_NOT_FOUND,numID));
            return;
        }

        Task t = tasks.get(numID - 1);

        ts.completeTask(t.getId());
        System.out.println("任务完成☑️");
    }
    //删除任务
    private void deleteTaskUI(){
        List<Task>tasks = ts.getAllTask();

        if (tasks.isEmpty()){
            System.out.println(Message.IF_TASKS_EMPTY);
            return;
        }

        System.out.println("【现存任务】");
        listAllTasks(ts);
        System.out.println("输入编号以[删除]任务");
        System.out.print("编号:");
        int numID = input.nextInt();
        input.nextLine();

        if (numID < 1 || numID > tasks.size()){
            System.out.println(String.format(Message.TASK_NOT_FOUND,numID));
            return;
        }

        Task t = tasks.get(numID - 1);

        ts.delTask(t.getId());
        System.out.println(String.format(Message.TASK_DEL_SUCCESS,t.getTitle()));
    }
    //打印标题
    private void printUI(){
        System.out.println(Message.BANNER_TXT);
        System.out.println(Message.MENU_MAIN);
    }
    //开始番茄钟
    private void startPomodoro(){
        boolean flag_again = true;

        do {
            int minute = askDuration();
            PomodoroService service = new PomodoroService(minute);
            service.begin(reporter);
            reporter.report(Message.FOCUS_COMPLETE);

            flag_again = isTrueAgain();
        }while(flag_again);
    }
    //数据统计
    private void showStatistics(){
        System.out.println(Message.STATS_HEADER);

        int FocusTotal = ts.getTotalFocusCount();
        System.out.println(String.format(Message.STATS_TOTAL_FOCUS,FocusTotal));

        List<Task> HIGHtasks = ts.getHighPRIPendingTask();
        System.out.println(Message.STATS_HIGH_TASK_HEADER);
        if(HIGHtasks.isEmpty()){
            System.out.println(Message.STATS_NO_HIGH_TASK);
        }else {
            for (Task t : HIGHtasks) {
                System.out.println("-"+t.getTitle());
            }
        }

        Optional<Task> TopFocusTask = ts.getTopFocusTask();
        if(TopFocusTask.isPresent()){
            System.out.println(String.format(Message.STATS_TOP_TASK,TopFocusTask.get().getTitle(),
                    TopFocusTask.get().getFocusCount()));
        }else{
            System.out.println(Message.STATS_NO_TOP_TASK);
        }

    }

    private boolean isTrueAgain(){
        while (true) {
            System.out.print("你要再来一次吗？（输入y/n）:");
            String choice = input.nextLine().trim(); // 去个空格

            if (choice.equals("y") || choice.equals("Y")) {
                return true;
            } else if (choice.equals("n") || choice.equals("N")) {
                return false;
            } else {
                System.out.println("输入不合法，只能输入 y 或 n，再试一次");
            }
        }
    }

    private int askDuration(){
        //将“询问”这个行为独立成方法
        //不合法就一直问...
        while (true) {
            System.out.println(Message.INPUT_FOCUSTIME);
            String raw = input.nextLine();
            String cleaned = raw.trim();//去掉两边空格

            try {
                return DurationValidator.validate(cleaned);
                //返回合法值
            } catch (InvalidDurationException e) {
                //e是一个InvalidDurationException的对象，getMessage()方法可以返回对应errorMessage
                System.out.println("⚠ " + e.getMessage() + "，请重新输入。");
            }
        }

    }

    private String askPriority(){
        String priority;
        while (true) {
            System.out.print("请输入优先级(LOW,MEDIUM,HIGH):");
            priority = input.nextLine();
            boolean flag = isRealPriority(priority);

            if (!flag) {
                System.out.println(Message.INPUT_ERROR+" 请重新输入");
            }else{
                break;
            }
        }
        return priority;
    }

    private boolean isRealPriority(String raw){
        Priority[] ans = Priority.values();
        for (Priority p:ans){
            if(raw.equals(String.valueOf(p))){
                return true;
            }
        }
        return false;
    }


}
