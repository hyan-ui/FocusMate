package com.focusmate.util;

import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;
import com.focusmate.service.TaskService;
import com.focusmate.storage.FileTaskStorage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {
    Path testPath = Paths.get("data","test","TestTaskData");
    TaskService ts;

    // 注意：如果没加带参构造，你可以用 Mockito 或者临时构造器，这里假设你已经有了可以注入 Storage 的构造器
    // 或者简单点，直接在测试里造一个空的临时的文件路径
    @BeforeEach
    void setUp(){
        FileTaskStorage storage = new FileTaskStorage(testPath);
        ts = new TaskService(storage);
    }
    @AfterEach
    void tearDown(){
        try {
            Files.deleteIfExists(testPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void 测试Stream统计_总专注次数() {
        // 造几个假任务并丢进 Service

        // 提示：给任务多加几次 incrementFocusCount()，然后断言 getTotalFocusCount() 是否等于预期
        Task t1 = new Task("t1",Priority.MEDIUM,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t2 = new Task("t2",Priority.MEDIUM,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t3 = new Task("t3",Priority.MEDIUM,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));

        t1.incrementFocusCount(5);
        t2.incrementFocusCount(7);
        t3.incrementFocusCount();

        ts.addTask(t1,t2,t3);

        assertEquals(13, ts.getTotalFocusCount());
        //ts.clear();
    }

    @Test
    void 测试Stream统计_高优先级待办() {
        // 造三个任务：高优待办、低优待办、高优已完成
        Task t1 = new Task("t1",Priority.MEDIUM,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t2 = new Task("t2",Priority.LOW,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t3 = new Task("t3",Priority.HIGH,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t4 = new Task(UUID.randomUUID(),"t4", TaskStatus.DONE,Priority.HIGH,7,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        // 伪代码：
        ts.addTask(t1,t2,t3,t4);
        assertEquals(1, ts.getHighPRIPendingTask().size() );
        // 断言过滤出来的任务标题是 "高优待办"
        //ts.clear();
    }

    @Test
    void 测试Stream统计_最高专注任务() {
        // 造两个任务，其中一个专注次数拉满
        Task t1 = new Task("t1",Priority.HIGH,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));
        Task t2 = new Task(UUID.randomUUID(),"t2", TaskStatus.DONE,Priority.HIGH,7,LocalDateTime.parse("2026-12-12T15:46:43.853131600"));

        ts.addTask(t1,t2);

        Optional<Task> top = ts.getTopFocusTask();
        assertTrue(top.isPresent());
        assertEquals("t2", top.get().getTitle());

        ts.delTask(t1.getId());
        ts.delTask(t2.getId());
        assertTrue(ts.getTopFocusTask().isEmpty());
    }
}