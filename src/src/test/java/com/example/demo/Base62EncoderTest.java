package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Base62EncoderTest {

    @Test
    public void testEncodeMax41Bit() {
        // Max 41-bit integer: 2^41 - 1
        long max41Bit = 2199023255551L;
        String encoded = Base62Encoder.encode(max41Bit);
        
        System.out.println("Max 41-bit encoded string: " + encoded);
        assertTrue(encoded.length() <= 7, "Base62 encoded 41-bit ID must mathematically not exceed 7 characters");
    }
    
    @Test
    public void testEncodeZero() {
        assertEquals("0", Base62Encoder.encode(0L));
    }
}
