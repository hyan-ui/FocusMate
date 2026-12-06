package com.focusmate.util;

import com.focusmate.model.Priority;
import com.focusmate.model.Task;
import com.focusmate.model.TaskStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void 测试构造器与默认值() {
        Task t = new Task("复习 Java",LocalDateTime.now());
        assertNotNull(t.getId());
        assertEquals("复习 Java", t.getTitle());
        assertEquals(TaskStatus.TODO, t.getStatus());
        assertEquals(Priority.MEDIUM, t.getPriority());
        assertEquals(0, t.getFocusCount());
    }

    @Test
    void 测试toString的CSV格式() {
        UUID id = UUID.randomUUID();
        Task t = new Task(id, "打Boss", TaskStatus.DONE, Priority.HIGH, 5, LocalDateTime.parse("2026-12-06T09:50:03.639600100"));

        String expected = id.toString() + "|打Boss|DONE|HIGH|5|2026-12-06T09:50:03.639600100";
        assertEquals(expected, t.toString());
    }
}