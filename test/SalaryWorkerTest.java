import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class SalaryWorkerTest {

    SalaryWorker s1;

    @BeforeEach
    void setUp() {
        s1 = new SalaryWorker("002", "Sal", "Arry", "Ms.", 1999, 50, 104000);
    }

    @Test
    void setAnnualSalary() {
        s1.setAnnualSalary(20000);
        assertEquals(20000, s1.getAnnualSalary());
    }

    @Test
    void calculateWeeklyPay() {
        assertEquals(2000, s1.calculateWeeklyPay(40));
    }

    @Test
    void testToString() {
        s1.setID("200");
        s1.setFirstName("Sob");
        s1.setLastName("Smith");
        s1.setTitle("Mrs.");
        s1.setYOB(1990);
        s1.setHourlyPayRate(15);
        s1.setAnnualSalary(50000);
        assertEquals("SalaryWorker{IDNum='200', firstName='Sob', lastName='Smith', title='Mrs.', YOB='1990', hourlyPayRate='15.0', annualSalary='50000.0'}", s1.toString());
    }
}