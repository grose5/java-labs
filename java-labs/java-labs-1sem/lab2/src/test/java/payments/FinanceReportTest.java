package payments;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FinanceReportTest {
    @Test
    void test1parameter() {
        Payment[] payments = {new Payment("Фил", 2, 2, 2, 2)};
        FinanceReport report = new FinanceReport(payments, "Аня", 5, 5, 5);

        assertEquals("Аня", report.getReporter());
        assertEquals(5, report.getDay());
        assertEquals(5, report.getMonth());
        assertEquals(5, report.getYear());
        assertEquals(1, report.getLenArrPayAm());
    }

    @Test
    void test2default() {
        FinanceReport report = new FinanceReport();

        assertEquals("", report.getReporter());
        assertEquals(0, report.getDay());
        assertEquals(0, report.getMonth());
        assertEquals(0, report.getYear());
        assertEquals(0, report.getLenArrPayAm());
    }

    @Test
    void test3Copy() {
        Payment[] payments = {new Payment("Фил", 2, 2, 2, 2)};
        FinanceReport orig = new FinanceReport(payments, "Аня", 5, 5, 5);
        FinanceReport copied = new FinanceReport(orig);

        assertEquals("Аня", copied.getReporter());
        assertEquals(5, copied.getDay());
        assertEquals(5, copied.getMonth());
        assertEquals(5, copied.getYear());
        assertEquals(1, copied.getLenArrPayAm());

        assertNotSame(orig.getPayments(), copied.getPayments());
    }

    @Test
    void testGetPayment() {
        Payment pay = new Payment("Фил", 1, 2, 3, 4);
        FinanceReport report = new FinanceReport(new Payment[]{pay}, "Аня", 5, 6, 7);

        assertEquals("Фил", report.getPayment(0).getName());
    }

    @Test
    void testGetPaymentThrowsException() {
        FinanceReport report = new FinanceReport();

        assertThrows(IllegalArgumentException.class, () -> report.getPayment(0));
        assertThrows(IllegalArgumentException.class, () -> report.getPayment(-1));
    }

    @Test
    void testSetPayment() {
        FinanceReport report = new FinanceReport(new Payment[1], "Аня", 5, 6, 7);
        Payment newPayment = new Payment("Фил", 1, 2, 3, 4);

        report.setPayment(0, newPayment);

        assertEquals("Фил", report.getPayment(0).getName());
    }

    @Test
    void testSetPaymentThrowsException() {
        FinanceReport report = new FinanceReport();

        assertThrows(IllegalArgumentException.class,
                () -> report.setPayment(0, new Payment("Тест", 1, 1, 2025, 1000)));

        assertThrows(IllegalArgumentException.class,
                () -> report.setPayment(-1, new Payment("Тест", 1, 1, 2025, 1000)));
    }

    @Test
    void testGetArrPayAmReturnsCopy() {
        Payment payment = new Payment("Фил", 1, 2, 3, 4);
        FinanceReport report = new FinanceReport(new Payment[]{payment}, "Аня", 5, 6, 7);

        Payment[] array = report.getPayments();

        assertEquals(1, array.length);
        assertEquals("Фил", array[0].getName());
    }

    @Test
    void testToString() {
        Payment payment = new Payment("Фил", 15, 10, 2007, 24004);
        FinanceReport report = new FinanceReport(new Payment[]{payment}, "Женя", 13, 11, 2025);

        String expected = "[Автор: Женя, дата: 13.11.2025, Платежи: [\n\t Плательщик: Фил , дата: 15.10.2007 сумма: 240 руб. 04 коп. ]]";
        assertEquals(expected, report.toString());
    }
}
