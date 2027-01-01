/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256.probe;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * Probe threads.
 *
 * @since 0.3.0
 */
public final class ProbeThreads {

    /**
     * Number of threads.
     */
    private final int total;

    /**
     * Ctor.
     *
     * @param size Number of threads
     */
    public ProbeThreads(final int size) {
        this.total = size;
    }

    /**
     * Build the executor service.
     *
     * @return Executor service
     */
    public ExecutorService service() {
        final int size;
        if (this.total == 0) {
            size = 1;
        } else {
            size = this.total;
        }
        final ThreadFactory factory = Executors.defaultThreadFactory();
        return Executors.newFixedThreadPool(
            size,
            task -> {
                final Thread thread = factory.newThread(task);
                thread.setDaemon(true);
                return thread;
            }
        );
    }
}
