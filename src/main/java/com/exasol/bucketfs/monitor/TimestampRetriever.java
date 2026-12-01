package com.exasol.bucketfs.monitor;

import java.time.Instant;

import com.exasol.bucketfs.monitor.BucketFsMonitor.State;
import com.exasol.bucketfs.monitor.BucketFsMonitor.StateRetriever;

/**
 * Retrieves the initial {@link TimestampState}, i.e. the current instant in time. This allows rejecting events that
 * happened at an earlier point in time.
 */
public class TimestampRetriever implements StateRetriever {
    /** Create a retriever that captures the current time as its initial state. */
    public TimestampRetriever() {
        // Empty constructor required to add JavaDoc comment
    }

    @Override
    public State getState() {
        return TimestampState.lowResolution(Instant.now());
    }
}
