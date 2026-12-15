package com.health.common.core.util;

public class SnowflakeIdGenerator {
    private static final SnowflakeIdGenerator INSTANCE = new SnowflakeIdGenerator(1, 1);
    private final long workerId;
    private long lastTimestamp = -1L;
    private long seq = 0L;

    private SnowflakeIdGenerator(long workerId, long datacenterId) { this.workerId = workerId; }
    public static SnowflakeIdGenerator getInstance() { return INSTANCE; }

    public synchronized long nextId() {
        long ts = System.currentTimeMillis();
        if (ts < lastTimestamp) throw new RuntimeException("clock moved backwards");
        if (ts == lastTimestamp) { seq = (seq + 1) & 4095; if (seq == 0) ts = waitNext(ts); }
        else seq = 0L;
        lastTimestamp = ts;
        return ((ts - 1609459200000L) << 22) | (workerId << 12) | seq;
    }

    private long waitNext(long ts) { while (ts <= lastTimestamp) ts = System.currentTimeMillis(); return ts; }
}
