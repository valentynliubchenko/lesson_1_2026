package ua.nure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestMyApp {
    @Test
    public void test1() {
        String s = "Hello World";
        Assertions.assertEquals("Hello World", s);
    }
    @Test
    public void test2() {
        String s = "Hello World";
        Assertions.assertEquals("Hello World", s);
    }
    @Test
    public void test3() {
        String s = "Hello World";
        Assertions.assertEquals("Hello World", s);
    }
    @Test
    public void testSum() {
        String s = "Hello World";
        Assertions.assertEquals(5, App.sum(2,3));
    }
    @Test
    public void testSumGreater100() {
        String s = "Hello World";
        Assertions.assertEquals(100, App.sum(200,300));
    }

    @Test
    public void testSumLess0() {
        String s = "Hello World";
        Assertions.assertEquals(0, App.sum(-200,-300));
    }

    @Test
    public void testSumLess2() {
        String s = "Hello World";
        Assertions.assertEquals(0, App.sum(-200,-300));
    }

    @Test
    public void testSumLess3() {
        String s = "Hello World";
        Assertions.assertEquals(0, App.sum(-200,-300));
    }
    @Test
    public void testSumLess4() {
        String s = "Hello World";
        Assertions.assertEquals(0, App.sum(-200,-300));
    }

}
