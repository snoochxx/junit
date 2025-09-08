import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMul() {
        assertEquals(20, Main.mul(4, 5));
        assertEquals(0, Main.mul(7, 0));
        assertEquals(15, Main.mul(3, 5));
    }

    @Test
    void testMul2() {
        assertEquals(20, Main.mul2(4, 5));
        assertEquals(0, Main.mul2(7, 0));
        assertEquals(15, Main.mul2(3, 5));
    }

    @Test
    void testMul3() {
        assertEquals(20, Main.mul3(4, 5));
        assertEquals(0, Main.mul3(7, 0));
        assertEquals(15, Main.mul3(3, 5));
    }

    @Test
    void testMul4() {
        assertEquals(20, Main.mul4(4, 5));
        assertEquals(0, Main.mul4(7, 0));
        assertEquals(15, Main.mul4(3, 5));
    }

    @Test
    void testMul5() {
        assertEquals(20, Main.mul5(4, 5));
        assertEquals(0, Main.mul5(7, 0));
        assertEquals(15, Main.mul5(3, 5));
    }

    @Test
    void testMul6() {
        // Допуск ±1, так как метод через log/exp
        assertTrue(Math.abs(Main.mul6(4, 5) - 20) <= 1);
        assertTrue(Math.abs(Main.mul6(3, 5) - 15) <= 1);
        assertTrue(Math.abs(Main.mul6(7, 0) - 0) <= 1);
    }

    @Test
    void testMul7() {
        assertEquals(20, Main.mul7(4, 5));
        assertEquals(0, Main.mul7(7, 0));
        assertEquals(15, Main.mul7(3, 5));
    }

    @Test
    void testSquare() {
        assertEquals(16, Main.square(4));
        assertEquals(25, Main.square(5));
        assertEquals(0, Main.square(0));
    }

    @Test
    void testMul5NegativeB() {
        // Проверка выброса исключения при отрицательном b
        assertThrows(NegativeArraySizeException.class, () -> Main.mul5(3, -1));
    }
}
