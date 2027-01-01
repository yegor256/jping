/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256.probe;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Test case for {@link ProbeThreads}.
 *
 * @since 0.3.0
 */
final class ProbeThreadsTest {

    @Test
    void createsExecutor() {
        final ProbeExecution execution = new ProbeExecution(new ProbeThreads(0).service());
        try {
            MatcherAssert.assertThat(execution.shutdown(), Matchers.is(false));
        } finally {
            execution.close();
        }
    }

    @Test
    void createsDaemonWorkerForDefaultSize() throws Exception {
        MatcherAssert.assertThat(
            "The default probe worker must be a daemon",
            ProbeThreadsTest.daemon(0), Matchers.is(true)
        );
    }

    @Test
    void createsDaemonWorkerForConfiguredSize() throws Exception {
        MatcherAssert.assertThat(
            "A configured probe worker must be a daemon",
            ProbeThreadsTest.daemon(2), Matchers.is(true)
        );
    }

    private static boolean daemon(final int size) throws Exception {
        final AtomicBoolean daemon = new AtomicBoolean();
        try (ProbeExecution execution = new ProbeExecution(new ProbeThreads(size).service())) {
            execution.submit(() -> daemon.set(Thread.currentThread().isDaemon())).get(
                5L, TimeUnit.SECONDS
            );
        }
        return daemon.get();
    }
}
