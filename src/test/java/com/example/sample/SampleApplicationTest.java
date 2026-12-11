package com.example.sample;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest
public class SampleApplicationTest {

    @Autowired
    private GreetingService greetingService;

    @Test
    public void loadsApplicationContextAndWiresService() {
        assertEquals("Hello, Spring!", greetingService.greet("Spring"));
    }
}
