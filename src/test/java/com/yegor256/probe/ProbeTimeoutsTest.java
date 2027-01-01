/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256.probe;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Test case for {@link ProbeTimeouts}.
 *
 * @since 0.3.0
 */
final class ProbeTimeoutsTest {

    @Test
    void exposesConnectTimeout() {
        MatcherAssert.assertThat(
            new ProbeTimeouts(5, 7).connect(),
            Matchers.equalTo(5)
        );
    }

    @Test
    void exposesReadTimeout() {
        MatcherAssert.assertThat(
            new ProbeTimeouts(5, 7).read(),
            Matchers.equalTo(7)
        );
    }

    @Test
    void rejectsNegativeConnectTimeout() {
        Assertions.assertThrows(
            IllegalArgumentException.class, () -> new ProbeTimeouts(-1, 7)
        );
    }

    @Test
    void rejectsNegativeReadTimeout() {
        Assertions.assertThrows(
            IllegalArgumentException.class, () -> new ProbeTimeouts(5, -1)
        );
    }

    @Test
    void acceptsZeroTimeouts() {
        final ProbeTimeouts limits = new ProbeTimeouts(0, 0);
        MatcherAssert.assertThat(limits.connect(), Matchers.equalTo(0));
        MatcherAssert.assertThat(limits.read(), Matchers.equalTo(0));
    }
}
