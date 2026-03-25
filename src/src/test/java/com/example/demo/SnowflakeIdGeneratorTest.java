package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SnowflakeIdGeneratorTest {

    @Test
    public void testGeneratorLimits() {
        SnowflakeIdGenerator generator = new SnowflakeIdGenerator(1L);
        long id = generator.nextId();
        assertTrue(id > 0);
        // Max 41-bit integer is 2^41 - 1
        long max41Bit = 2199023255551L;
        assertTrue(id <= max41Bit, "ID must fit strictly within 41 bits to comply with Base62 specs");
    }
}
