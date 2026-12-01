package com.testinium.step;

import com.thoughtworks.gauge.Step;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutionOrderSteps {
    private static final AtomicInteger sequence = new AtomicInteger();

    @Step("Record All in One execution order for <specPath>")
    public void recordExecutionOrder(String specPath) {
        System.out.printf("[ALL_IN_ONE_ORDER] sequence=%d spec=%s timestamp=%s thread=%s%n",
                sequence.incrementAndGet(), specPath, Instant.now(),
                Thread.currentThread().getName());
    }
}
