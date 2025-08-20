package com.zengcode.java21.features.virtualthread;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class VirtualThreadsDemoTest {

    @Test
    void runManyTasks_should_complete_all_tasks() throws Exception {
        int n = 5_000;

        // ให้เวลาเผื่อ 10 วินาที (กว้างๆ กันเครื่องช้า/CI)
        int completed = assertTimeoutPreemptively(Duration.ofSeconds(10),
                () -> VirtualThreadsDemo.runManyTasks(n));

        assertEquals(n, completed, "ทุกงานควรถูกทำจนเสร็จครบ");
    }

}