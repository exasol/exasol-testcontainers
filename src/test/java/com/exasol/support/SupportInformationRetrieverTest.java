package com.exasol.support;

import static com.exasol.containers.ExitType.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.testcontainers.containers.Container.ExecResult;

import com.exasol.containers.ExasolContainer;

@ExtendWith(MockitoExtension.class)
class SupportInformationRetrieverTest {
    @Mock
    private ExasolContainer container;

    @Test
    void copiesGeneratedArchiveToConfiguredDirectory(@TempDir final Path directory)
            throws IOException, InterruptedException {
        final SupportInformationRetriever retriever = new SupportInformationRetriever(this.container);
        final Path targetDirectory = directory.resolve("support");
        retriever.mapTargetDirectory(targetDirectory);
        retriever.monitorExit(EXIT_ANY);
        final ExecResult result = mock(ExecResult.class);
        when(result.getStdout()).thenReturn("Created /exa/tmp/support/exacluster_debuginfo_test.tar.gz\n");
        when(this.container.execInContainer("exasupport", "-d", "0")).thenReturn(result);

        retriever.run(EXIT_SUCCESS);

        verify(this.container).copyFileFromContainer("/exa/tmp/support/exacluster_debuginfo_test.tar.gz",
                targetDirectory.resolve("exacluster_debuginfo_test.tar.gz").toString());
        assertTrue(Files.isDirectory(targetDirectory));
    }

    @Test
    void doesNotCopyWhenArchiveGenerationFails(@TempDir final Path directory)
            throws IOException, InterruptedException {
        final SupportInformationRetriever retriever = new SupportInformationRetriever(this.container);
        retriever.mapTargetDirectory(directory);
        retriever.monitorExit(EXIT_ANY);
        final ExecResult result = mock(ExecResult.class);
        when(result.getExitCode()).thenReturn(1);
        when(result.getStderr()).thenReturn("failed");
        when(this.container.execInContainer("exasupport", "-d", "0")).thenReturn(result);

        retriever.run(EXIT_SUCCESS);

        verify(this.container, never()).copyFileFromContainer(anyString(), anyString());
    }

    @Test
    void doesNotGenerateArchiveForUnmonitoredExit(@TempDir final Path directory) {
        final SupportInformationRetriever retriever = new SupportInformationRetriever(this.container);
        retriever.mapTargetDirectory(directory);
        retriever.monitorExit(EXIT_ERROR);

        retriever.run(EXIT_SUCCESS);

        verifyNoInteractions(this.container);
    }
}
