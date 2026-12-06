package com.focusmate.util;


import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;
import com.focusmate.storage.FileTaskStorage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileTaskStorageTest {

    // 测试用的临时文件路径
    private final Path testFilePath = Paths.get("data", "test_tasks.csv");

    // 每个测试跑完后，自动清理临时文件，保持环境干净
    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(testFilePath);
    }

    @Test
    void 测试读写闭环_写入后能完美读取() throws IOException {
        // 1. 准备数据
        FileTaskStorage storage = new FileTaskStorage(testFilePath);

        Task t1 = new Task("任务A",LocalDateTime.now());
        Task t2 = new Task("任务B", LocalDateTime.now());
        t2.setStatus(TaskStatus.DONE);
        t2.setPriority(Priority.HIGH);
        t2.incrementFocusCount();

        List<Task> originalTasks = new ArrayList<>();
        originalTasks.add(t1);
        originalTasks.add(t2);

        // 2. 写入
        storage.saveTasks(originalTasks);

        // 3. 读取
        List<Task> loadedTasks = storage.loadTasks();

        // 4. 断言验证（严谨校验每一个字段）
        assertEquals(2, loadedTasks.size()); // 数量一致

        Task loadedT1 = loadedTasks.get(0);
        assertEquals(t1.getId(), loadedT1.getId()); // UUID 一致
        assertEquals("任务A", loadedT1.getTitle());
        assertEquals(TaskStatus.TODO, loadedT1.getStatus());
        assertEquals(Priority.MEDIUM, loadedT1.getPriority());
        assertEquals(0, loadedT1.getFocusCount());

        Task loadedT2 = loadedTasks.get(1);
        assertEquals("任务B", loadedT2.getTitle());
        assertEquals(TaskStatus.DONE, loadedT2.getStatus()); // 状态一致
        assertEquals(Priority.HIGH, loadedT2.getPriority()); // 优先级一致
        assertEquals(1, loadedT2.getFocusCount()); // 专注次数一致
    }

    @Test
    void 测试读取不存在的文件_返回空列表而非报错() throws IOException {
        FileTaskStorage storage = new FileTaskStorage(Paths.get("data", "不存在的文件.csv"));

        List<Task> tasks = storage.loadTasks();

        assertNotNull(tasks);
        assertTrue(tasks.isEmpty());
    }
}