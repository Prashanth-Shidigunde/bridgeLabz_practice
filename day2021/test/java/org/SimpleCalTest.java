package org;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCalTest {
    @Test
    public void twoPlusShouldEqualFour(){
        SimpleCal simpleCal = new SimpleCal();
        assertEquals(4,simpleCal.add(2,2));
        //assertTrue(simpleCal.add(2,2)==4);
    }
    @Test
    public void threePlusSevenEqualFour(){
        SimpleCal simpleCal = new SimpleCal();
        assertEquals(10,simpleCal.add(3,7));
        //assertTrue(simpleCal.add(2,2)==4);
    }


}