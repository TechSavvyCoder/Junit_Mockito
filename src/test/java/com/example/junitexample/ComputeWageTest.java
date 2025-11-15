package com.example.junitexample;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class ComputeWageTest {

    ComputeWage obj = new ComputeWage();

    @Mock
    Bonus_Interface b;

    @InjectMocks
    ComputeWage cw;

    @BeforeEach
    public void initEach(){
        ByteArrayInputStream in = new ByteArrayInputStream("Diego\nregular\n35".getBytes());
        System.setIn(in);

        MockitoAnnotations.openMocks(this);
    }

    @Test
    void acceptData() {
        obj.acceptData();
        assertEquals("Diego", obj.getName());
        assertEquals("regular", obj.getEmpType());
        assertEquals(35, obj.getHours());
    }

    @Test
    void computeWage() {
        obj.acceptData();
        obj.computeWage();

        assertEquals(525.0, obj.getgTotal());
    }

    @Test
    void computeWageWithOT() {
        ByteArrayInputStream in = new ByteArrayInputStream("Diego\nregular\n45".getBytes());
        System.setIn(in);

        obj.acceptData();
        obj.computeWage();

        assertEquals(682.5, obj.getgTotal());
    }

    @Test
    void displayWage() {
        obj.acceptData();
        obj.computeWage();

        PrintStream originalOut = System.out;
        ByteArrayOutputStream captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captor));

        obj.displayWage();
        assertEquals(captor.toString().trim(),"The total Wage of Diego is 525.0");

        System.setOut(originalOut);
    }

    @Test
    void testError(){
        ByteArrayInputStream in = new ByteArrayInputStream("Diego\nregular\nxx\n35".getBytes());
        System.setIn(in);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captor));

        obj.acceptData();
        assertTrue(new String(captor.toByteArray()).contains("You didn't enter a valid number"));

        System.setOut(originalOut);
    }

    @Test
    void addBonus() {
        Bonus_Implement ref = new Bonus_Implement();

        obj.acceptData();
        obj.computeWage();
        obj.addBonus(ref);

        assertEquals(2525.0, obj.getgTotal());
    }

    @Test
    void bonus2withM() {
        obj.acceptData();
        obj.computeWage();

        Mockito.when(b.Bonus(Mockito.anyString())).thenReturn(2000.0);

        PrintStream originalOut = System.out;
        ByteArrayOutputStream captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captor));

        obj.addBonus(b);
        assertEquals("The total Wage with bonus is 2525.0", captor.toString().trim());

        System.setOut(originalOut);
    }
}