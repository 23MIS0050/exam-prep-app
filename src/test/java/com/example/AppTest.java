package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest
{
    @Test 
    public void addTest()
    {
        App ob = new App();
        assertEquals(5,ob.add(3, 2));
    }
}