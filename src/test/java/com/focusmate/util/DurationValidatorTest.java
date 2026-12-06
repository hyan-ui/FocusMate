package com.focusmate.util;

import com.focusmate.exception.InvalidDurationException;
import com.focusmate.model.Priority;
import com.focusmate.model.TaskStatus;
import com.focusmate.util.DurationValidator;
import com.focusmate.model.Task;
import com.focusmate.storage.FileTaskStorage;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

    class DurationValidatorTest {

        /*全自动测试机
        * 专为测试而生，从此以后测试不再手输*/

        @Test//用于标记junit测试方法
        void 正常输入_返回数字() throws Exception {
            assertEquals(25, DurationValidator.validate("25"));
        }

        /*语法“断言相等”
        * 和“断言”类似，下一个绝对的判断：在预期的功能中绝对成立的“恒等式（表达式？maybe）”
        * 如果不成立，那么就是bug或实现不对（后置条件实现错误）
        * 断言相等[assertEquals] 即输入值所得输出与预期输出相同，不同就报错*/


        @Test
        void 两边有空格_也能通过() throws Exception {
            assertEquals(25, DurationValidator.validate(" 25 "));
        }

        @Test
        void 不是数字_抛异常() {
            assertThrows(InvalidDurationException.class,
                    () -> DurationValidator.validate("abc"));
        }

        /*断言异常，即此输入断定其会引发某个异常（或该异常的超类）*/

        @Test
        void 零_抛异常() {
            assertThrows(InvalidDurationException.class,
                    () -> DurationValidator.validate("0"));
        }

        @Test
        void 超过上限_抛异常() {
            assertThrows(InvalidDurationException.class,
                    () -> DurationValidator.validate("121"));
        }

        @Test
        void 写入测试() throws IOException {
            FileTaskStorage storage = new FileTaskStorage(Paths.get("data","test","task.csv"));

            Task task1 = new Task("复习 Java", LocalDateTime.now());
            Task task2 = new Task("打 Boss",LocalDateTime.now());
            task2.setPriority(Priority.HIGH); // 改一下优先级，测试枚举
            task2.incrementFocusCount();      // 专注次数 +1，测试 int

            List<Task> originalList = new ArrayList<>();
            originalList.add(task1);
            originalList.add(task2);

            // 2. 执行写入（存进文件）
            storage.saveTasks(originalList);

            // 3. 执行读取（从文件还原）
            List<Task> loadedList = storage.loadTasks();

            // 4. 断言验证（对比读出来的和原本的是不是一样）
            // ① 验证数量：应该有 2 个任务
            assertEquals(2, loadedList.size());

            // ② 验证内容：第一个任务是 "复习 Java"
            Task loadedTask1 = loadedList.get(0);
            assertEquals("复习 Java", loadedTask1.getTitle());
            assertEquals(TaskStatus.TODO, loadedTask1.getStatus());
            assertEquals(Priority.MEDIUM, loadedTask1.getPriority());

            // ③ 验证内容：第二个任务是 "打 Boss"，优先级 HIGH，专注 1 次
            Task loadedTask2 = loadedList.get(1);
            assertEquals("打 Boss", loadedTask2.getTitle());
            assertEquals(Priority.HIGH, loadedTask2.getPriority());
            assertEquals(1, loadedTask2.getFocusCount());

            // ④ 验证 ID 是否一样（UUID 能完美还原）
            assertEquals(task1.getId(), loadedTask1.getId());

            System.out.println("✅ 测试通过！读写闭环完美运行！");
        }
    }

