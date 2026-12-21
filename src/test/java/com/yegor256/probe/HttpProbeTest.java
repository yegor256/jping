/*
 * SPDX-FileCopyrightText: Copyright (c) 2023 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.yegor256.probe;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.CacheRequest;
import java.net.CacheResponse;
import java.net.ResponseCache;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Test case for {@link HttpProbe}.
 *
 * @since 0.3.0
 */
final class HttpProbeTest {

    @Test
    void probesReachableFileUri(@TempDir final Path temp) throws Exception {
        final Path file = temp.resolve("one.txt");
        Files.write(file, Collections.singleton("data"), StandardCharsets.UTF_8);
        MatcherAssert.assertThat(
            new HttpProbe().probe(file.toUri().toString()).successful(),
            Matchers.is(true)
        );
    }

    @Test
    void reportsUrlWithoutSchemeAsUnreachable() {
        MatcherAssert.assertThat(
            new HttpProbe().probe("www.google.com").successful(),
            Matchers.is(false)
        );
    }

    @Test
    void ignoresCachedResponseForUnreachableUrl() {
        final ResponseCache previous = ResponseCache.getDefault();
        ResponseCache.setDefault(new HttpProbeTest.FakeCache());
        try {
            MatcherAssert.assertThat(
                new HttpProbe().probe("http://127.0.0.1:1/").successful(),
                Matchers.is(false)
            );
        } finally {
            ResponseCache.setDefault(previous);
        }
    }

    @Test
    void returnsNewProbeWithTimeouts() {
        MatcherAssert.assertThat(
            new HttpProbe().withTimeouts(new ProbeTimeouts(1, 2)),
            Matchers.instanceOf(HttpProbe.class)
        );
    }

    /**
     * Response cache that always answers with a successful response.
     *
     * @since 0.3.0
     */
    private static final class FakeCache extends ResponseCache {

        @Override
        public CacheResponse get(final URI uri, final String method,
            final Map<String, List<String>> headers) {
            return new HttpProbeTest.FakeResponse();
        }

        @Override
        public CacheRequest put(final URI uri, final URLConnection connection) {
            return null;
        }
    }

    /**
     * Cached successful response with an empty body.
     *
     * @since 0.3.0
     */
    private static final class FakeResponse extends CacheResponse {

        @Override
        public Map<String, List<String>> getHeaders() {
            return Collections.singletonMap(
                null, Collections.singletonList("HTTP/1.1 200 OK")
            );
        }

        @Override
        public InputStream getBody() {
            return new ByteArrayInputStream(new byte[0]);
        }
    }
}
