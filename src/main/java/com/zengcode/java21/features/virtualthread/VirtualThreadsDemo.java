package com.zengcode.java21.features.virtualthread;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class VirtualThreadsDemo {
    public static int runManyTasks(int n) throws Exception {
        try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
            @SuppressWarnings("unchecked")
            Future<Integer>[] futures = new Future[n];

            for (int i = 0; i < n; i++) {
                final int idx = i;
                futures[i] = exec.submit(() -> {
                    Thread.sleep(5); // สมมติ I/O
                    return idx;
                });
            }

            // รอให้ครบทุกงาน
            for (Future<Integer> f : futures) {
                f.get();
            }
            return futures.length;
        }
    }
}