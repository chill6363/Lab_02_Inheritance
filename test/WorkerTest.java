import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class WorkerTest {

    Worker w1;

    @BeforeEach
    void setUp() {
        w1 = new Worker("001", "Rob", "Robertson", "Mr.", 1978, 21.5);
    }

    @Test
    void setHourlyPayRate() {
        w1.setHourlyPayRate(5.5);
        assertEquals(5.5, w1.getHourlyPayRate());
    }

    @Test
    void calculateWeeklyPay() {
        assertEquals(1505, w1.calculateWeeklyPay(60));
    }

    @Test
    void testToString() {
        w1.setID("100");
        w1.setFirstName("Bob");
        w1.setLastName("Smith");
        w1.setTitle("Mx.");
        w1.setYOB(2000);
        w1.setHourlyPayRate(5.5);
        assertEquals("Worker{IDNum='100', firstName='Bob', lastName='Smith', title='Mx.', YOB='2000', hourlyPayRate='5.5'}", w1.toString());
    }
}