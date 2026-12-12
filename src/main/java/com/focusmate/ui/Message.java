package com.focusmate.ui;

public final class Message {
    private Message(){}

    //无占位符
    public final static String BANNER_TXT =
            "==============================\n" +
        "   \uD83C\uDF45 FocusMate 番茄钟 v0.2.0\n" +
            "==============================";

    public final static String MENU_MAIN = "\n【主菜单】\n1. 管理任务\n2. 开始番茄钟\n0. 退出";
    public final static String TASK_MENU = "\n【任务菜单】\n" +
            "1.打印任务列表\n" +
            "2.添加任务\n" +
            "3.完成任务\n" +
            "4.删除任务\n" +
            "5.查看数据统计\n"+
            "0.退出当前菜单";

    public final static String FOCUS_COMPLETE = "🎉 时间到！完成一次专注！\n专注次数+1";

    public final static String INPUT_FOCUSTIME = "请输入本次专注时长（范围:1~120min）:";
    public final static String GET_CHOICE = "请输入选项:";
    public final static String IF_TASKS_EMPTY = "📭 当前没有任何任务，快去添加一个吧！";

    public final static String AGAIN_CHOICE = "接下来，你的操作是?\n" +
            "1.打印任务列表\n"+
            "2.添加任务\n"+
            "3.完成任务\n"+
            "4.删除任务\n"+
            "5.查看数据统计\n"+
            "0.退出当前菜单";
    public final static String INPUT_ERROR = "输入不合法";

    // 带占位符
    public static final String TASK_ADD_SUCCESS = "✅ 任务【%s】添加成功！";
    public static final String TASK_DEL_SUCCESS = "任务【%s】删除成功！";
    public static final String TASK_NOT_FOUND = "⚠ 找不到序号为 %d 的任务，请重新输入。";
    public static final String INPUT_EMPTY = "⚠ 输入不能为空！";
    public final static String EXIT_CURRENT_MENU = "已退出%s菜单";
    public static final String INPUT_CHOICE_ERROR = "输入选项不正确！";

    // 菜单项
    public static final String TASK_LIST_HEADER = "📋 当前任务列表：";
    public static final String TASK_LIST_ITEM = "%d. [%s] %s (优先级:%s)";

    //专注计数项

    public static final String STATS_HEADER = "\n=== 数据统计 ===";
    public static final String STATS_TOTAL_FOCUS = "累计专注：%d 次";
    public static final String STATS_TOP_TASK = "🏆 专注最多的任务：【%s】(专注了 %d 次)";
    public static final String STATS_NO_TOP_TASK = "📭 还没有任何专注记录哦～";
    public static final String STATS_NO_HIGH_TASK = "🎉 太棒了，没有高优先级的待办任务！";
    public static final String STATS_HIGH_TASK_HEADER = " 高优先级待办任务：";
}
