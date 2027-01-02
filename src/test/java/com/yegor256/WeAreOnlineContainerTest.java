/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

/**
 * Method and container decisions for {@link WeAreOnline}.
 *
 * @since 0.3.0
 */
@OnlineMeans(url = "offline:fixture")
final class WeAreOnlineContainerTest {

    @Test
    void defersConnectivityUntilMethodEvaluation() {
        MatcherAssert.assertThat(
            new WeAreOnline().evaluateExecutionCondition(
                new WeAreOnlineDefaultContext(WeAreOnlineContainerTest.class)
            ).isDisabled(),
            Matchers.is(false)
        );
    }

    @Test
    @OnlineMeans(url = "offline:fixture", offline = true)
    void allowsOfflineOverride(final TestInfo info) {
        MatcherAssert.assertThat(
            new WeAreOnline().evaluateExecutionCondition(
                new WeAreOnlineDefaultContext(info.getTestMethod().get())
            ).isDisabled(),
            Matchers.is(false)
        );
    }

    @Test
    void keepsClassRestrictionForUnannotatedMethod(final TestInfo info) {
        MatcherAssert.assertThat(
            new WeAreOnline().evaluateExecutionCondition(
                new WeAreOnlineDefaultContext(info.getTestMethod().get())
            ).isDisabled(),
            Matchers.is(true)
        );
    }
}
