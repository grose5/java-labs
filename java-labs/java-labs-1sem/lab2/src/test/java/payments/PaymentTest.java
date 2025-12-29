package payments;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {
    @Test
    void test1() {
        Payment pay = new Payment("Мельников Евгений", 6, 12, 2022, 3450);

        assertEquals("Мельников Евгений", pay.getName());
        assertEquals(6, pay.getDay());
        assertEquals(12, pay.getMonth());
        assertEquals(2022, pay.getYear());
        assertEquals(3450, pay.getAmount());

        pay.setName("Разумов Филипп");
        pay.setDay(24);
        pay.setMonth(9);
        pay.setYear(2022);
        pay.setAmount(666);

        assertEquals("Разумов Филипп", pay.getName());
        assertEquals(24, pay.getDay());
        assertEquals(9, pay.getMonth());
        assertEquals(2022, pay.getYear());
        assertEquals(666, pay.getAmount());
    }

    @Test
    public void testEquals() {
        Payment pay1 = new Payment("Jenya", 1, 2, 2022, 666);
        Payment pay2 = new Payment("Jenya", 1, 2, 2022, 666);
        Payment pay3 = new Payment("Jenya", 5, 5, 2029, 999);

        assertEquals(pay1, pay2);
        assertNotEquals(pay1, pay3);
        assertEquals(pay1.hashCode(), pay2.hashCode());
        assertNotEquals(pay1.hashCode(), pay3.hashCode());
    }

    @Test
    public void testToString() {
        Payment pay = new Payment("Jenya", 1, 2, 2022, 666);
        String expected = "Payment{name='Jenya', day=1, month=2, year=2022, amount=666}";
        assertEquals(expected, pay.toString());

    }
}
