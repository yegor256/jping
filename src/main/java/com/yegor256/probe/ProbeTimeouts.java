/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256.probe;

/**
 * Probe timeouts.
 *
 * @since 0.3.0
 */
public final class ProbeTimeouts {

    /**
     * Read timeout.
     */
    private final int reading;

    /**
     * Connect timeout.
     */
    private final int connection;

    /**
     * Ctor.
     *
     * @param connect Connect timeout
     * @param read Read timeout
     * @throws IllegalArgumentException If a timeout is negative
     */
    public ProbeTimeouts(final int connect, final int read) {
        if (connect < 0) {
            throw new IllegalArgumentException(
                String.format("Connect timeout cannot be negative: %d", connect)
            );
        }
        if (read < 0) {
            throw new IllegalArgumentException(
                String.format("Read timeout cannot be negative: %d", read)
            );
        }
        this.connection = connect;
        this.reading = read;
    }

    /**
     * Connect timeout.
     *
     * @return Timeout in milliseconds
     */
    public int connect() {
        return this.connection;
    }

    /**
     * Read timeout.
     *
     * @return Timeout in milliseconds
     */
    public int read() {
        return this.reading;
    }
}
