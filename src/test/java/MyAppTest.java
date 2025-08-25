import org.junit.Test;

import static org.junit.Assert.*;

public class MyAppTest {
    MyApp myApp = new MyApp();

    @Test
    public void addMe() {
        assertEquals(5, myApp.addMe(2,3));

    }

    @Test
    public void divMe() {
        assertEquals(3, myApp.divMe(6,2));
    }

    @Test
    public void subMe() {
        assertEquals(1, myApp.subMe(3,2));
    }

    @Test
    public void mulMe() {
        assertEquals(6, myApp.mulMe(2,3));
    }
}