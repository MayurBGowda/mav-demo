package com.exam;

import org.junit.Assert;
import org.junit.Test;

public class AppTest 
{
    @Test
    public void testApp()
    {
        Assert.assertEquals(9, App.add(3, 6));
    }
}