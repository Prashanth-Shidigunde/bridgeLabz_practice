package org;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraderCheckTest {
    @Test
    public void fiftyNineShouldReturnF() throws Exception {
        GraderCheck gc = new GraderCheck();
        assertTrue(gc.determine(59)=='F');
    }

}