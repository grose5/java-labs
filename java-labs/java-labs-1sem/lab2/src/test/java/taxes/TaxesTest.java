package taxes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaxesTest {
    @Test
    public void test_1() {
        double[] monthlyEarnings = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        IncomeCertificate cert = new IncomeCertificate(2025, "Василий", "Яндекс", monthlyEarnings);
        assertEquals(2025, cert.getYear());
        assertEquals("Василий", cert.getName());
        assertEquals("Яндекс", cert.getOrganization());
        assertArrayEquals(monthlyEarnings, cert.getMonthlyEarnings(), 0.00001);
    }

    @Test
    public void test_2() {
        double[] arr = new double[12];
        assertThrows(IllegalArgumentException.class,
                () -> new IncomeCertificate(2025, null, "Яндекс", arr));

        assertThrows(IllegalArgumentException.class,
                () -> new IncomeCertificate(2025, "Василий", null, arr));

        assertThrows(IllegalArgumentException.class,
                () -> new IncomeCertificate(2025, "Василий", "Яндекс", null));
    }

    @Test
    public void test_3() {
        double[] arr = {1, 2, 3};
        assertThrows(IllegalArgumentException.class,
                () -> new IncomeCertificate(2025, "Василий", "Яндекс", arr));

        assertThrows(IllegalArgumentException.class,
                () -> new IncomeCertificate(-190, "Василий", "Яндекс", new double[12]));
    }

    @Test
    public void test_4() {
        double[] monthlyEarnings1 = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        double[] cumulativeEarnings1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        double[] cumulativeTaxes1 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

        IncomeCertificate cert1 = new IncomeCertificate(2025, "Василий", "Яндекс", monthlyEarnings1);

        TaxReturn tr1 = new TaxReturn(2025, "Василий", cert1);

        assertEquals(2025, tr1.getYear());
        assertEquals("Василий", tr1.getName());
        assertArrayEquals(monthlyEarnings1, tr1.getMonthlyEarnings(), 0.00001);
        assertArrayEquals(cumulativeEarnings1, tr1.getCumulativeEarnings(), 0.00001);
        assertArrayEquals(cumulativeTaxes1, tr1.getCumulativeTaxes(), 0.00001);
        assertEquals(0, tr1.getTotalTaxForYear());
    }

    @Test
    public void test_5() {
        double[] monthlyEarnings1 = {6000, 6000, 6000, 8000, 60000, 60000, 60000, 60000, 100000, 100000, 100000, 100000};
        double[] cumulativeEarnings1 = {6000, 12000, 18000, 26000, 86000, 146000, 206000, 266000, 366000, 466000, 566000, 666000};
        double[] cumulativeTaxes1 = {0, 0, 0, 260, 8060, 15860, 23660, 33280, 53280, 73280, 93280, 113280};

        IncomeCertificate cert1 = new IncomeCertificate(2025, "Василий", "Яндекс", monthlyEarnings1);

        TaxReturn tr1 = new TaxReturn(2025, "Василий", cert1);

        assertEquals(2025, tr1.getYear());
        assertEquals("Василий", tr1.getName());
        assertArrayEquals(monthlyEarnings1, tr1.getMonthlyEarnings(), 0.001);
        assertArrayEquals(cumulativeEarnings1, tr1.getCumulativeEarnings(), 0.001);
        assertArrayEquals(cumulativeTaxes1, tr1.getCumulativeTaxes(), 0.001);
        assertEquals(113280, tr1.getTotalTaxForYear(), 0.001);
    }


}
