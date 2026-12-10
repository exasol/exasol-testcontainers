package com.exasol.containers;

import static org.junit.jupiter.api.Assertions.fail;

import java.net.URI;
import java.net.http.*;
import java.time.Duration;

import com.exasol.containers.slc.ScriptLanguageContainer;
import com.exasol.containers.slc.ScriptLanguageContainer.Language;

final class SlcTestFixture {
    private static final long TIMESTAMP = System.currentTimeMillis();

    private SlcTestFixture() {
    }

    static ScriptLanguageContainer createSlc() {
        return ScriptLanguageContainer.builder()
                .alias("MY_SLC_" + TIMESTAMP)
                .language(Language.PYTHON)
                // Temporary workaround while the internal release endpoint is unavailable:
                // https://github.com/exasol/exasol-testcontainers/issues/312
                .url("https://github.com/exasol/script-languages-release/releases/download/13.1.0/"
                        + "template-Exasol-all-python-3.12_release_x64_13.1.0.tar.gz")
                .sha512sum("53dd6872bb7328c419381f5c8a4718a448bfd599c2d03480415c49f3e329c60ce4d96f7c15f4b195d0c076600402610922e5937504a8f47739a58deef8c26462")
                .build();
    }

    static void assertReleaseAvailable() {
        final URI uri = URI.create(createSlc().getUrl().toString());
        final String message = "SLC release is unavailable at " + uri
                + "; check network access and update the test fixture if the release URL changed";
        final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL).build();
        final HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(20))
                .method("HEAD", HttpRequest.BodyPublishers.noBody()).build();
        try {
            final int status = client.send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
            if (status < 200 || status >= 300) {
                fail(message + " (HTTP " + status + ")");
            }
        } catch (final InterruptedException exception) {
            Thread.currentThread().interrupt();
            fail(message, exception);
        } catch (final java.io.IOException exception) {
            fail(message, exception);
        }
    }
}
