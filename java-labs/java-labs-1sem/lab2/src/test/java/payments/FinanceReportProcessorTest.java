package payments;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class FinanceReportProcessorTest {
    @Test
    void testGetPaymentsWithStartingChar_FiltersCorrectly() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("Петров", 2, 2, 2025, 15000);
        Payment p3 = new Payment("Прилучный", 3, 3, 2025, 20000);

        FinanceReport orig = new FinanceReport(new Payment[]{p1, p2, p3}, "Аня", 1, 1, 2025);

        FinanceReport filtered1 = FinanceReportProcessor.getPaymentsWithStartingChar(orig, 'П');

        assertEquals(2, filtered1.getLenArrPayAm());
        assertEquals("Петров", filtered1.getPayment(0).getName());
        assertEquals("Прилучный", filtered1.getPayment(1).getName());


        FinanceReport filtered2 = FinanceReportProcessor.getPaymentsWithStartingChar(orig, 'Я');
        assertEquals(0, filtered2.getLenArrPayAm());
    }

    @Test
    void testGetPaymentsWithStartingChar_WithNullAndEmptyNames() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("", 2, 2, 2025, 15000); // пустое имя

        FinanceReport original = new FinanceReport(new Payment[]{p1, p2}, "Аня", 1, 1, 2025);

        FinanceReport filtered = FinanceReportProcessor.getPaymentsWithStartingChar(original, 'И');

        assertEquals(1, filtered.getLenArrPayAm());
        assertEquals("Иванченко", filtered.getPayment(0).getName());
    }

    @Test
    void testGetPaymentsWithAmountLessThan_FiltersCorrectly() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("Прилучный", 2, 2, 2025, 15000);
        Payment p3 = new Payment("Савватеев", 3, 3, 2025, 20000);

        FinanceReport original = new FinanceReport(new Payment[]{p1, p2, p3}, "Аня", 1, 1, 2025);

        FinanceReport filtered = FinanceReportProcessor.getPaymentsWithAmountLessThan(original, 16000);

        assertEquals(2, filtered.getLenArrPayAm());
        assertEquals("Иванченко", filtered.getPayment(0).getName());
        assertEquals("Прилучный", filtered.getPayment(1).getName());
    }

    @Test
    void testGetPaymentsWithAmountLessThan_NoMatches() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 20000);
        Payment p2 = new Payment("Прилучный", 2, 2, 2025, 25000);

        FinanceReport original = new FinanceReport(new Payment[]{p1, p2}, "Аня", 1, 1, 2025);

        FinanceReport filtered = FinanceReportProcessor.getPaymentsWithAmountLessThan(original, 10000);

        assertEquals(0, filtered.getLenArrPayAm());
    }

    @Test
    void testBothMethods_PreserveOriginalReport() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("Прилучный", 2, 2, 2025, 15000);

        FinanceReport original = new FinanceReport(new Payment[]{p1, p2}, "Аня", 1, 1, 2025);

        FinanceReport filteredByChar = FinanceReportProcessor.getPaymentsWithStartingChar(original, 'И');
        FinanceReport filteredByAmount = FinanceReportProcessor.getPaymentsWithAmountLessThan(original, 12000);

        assertEquals(1, filteredByChar.getLenArrPayAm());
        assertEquals(1, filteredByAmount.getLenArrPayAm());
        assertEquals(2, original.getLenArrPayAm());
        assertEquals("Иванченко", original.getPayment(0).getName());
        assertEquals("Прилучный", original.getPayment(1).getName());
    }

    @Test
    void test_task12_1() {
        Payment p1 = new Payment("Иванченко", 1, 2, 2025, 10000);
        Payment p2 = new Payment("Прилучный", 1, 2, 2025, 15000);
        Payment p3 = new Payment("Петров", 2, 2, 2025, 12000);

        FinanceReport rep = new FinanceReport(new Payment[]{p1, p2, p3}, "Аня", 1, 12, 2025);
        int total1 = FinanceReportProcessor.getTotalOnDate(rep, "01.02.25");
        int total2 = FinanceReportProcessor.getTotalOnDate(rep, "02.02.25");
        int total3 = FinanceReportProcessor.getTotalOnDate(rep, "03.03.25");
        assertEquals(25000, total1);
        assertEquals(12000, total2);
        assertEquals(0, total3);
    }

    @Test
    void test_task12_2a() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("Иванченко", 1, 2, 2025, 15000);
        Payment p3 = new Payment("Иванченко", 1, 3, 2025, 12000);
        Payment p4 = new Payment("Иванченко", 1, 4, 2025, 12000);

        FinanceReport rep = new FinanceReport(new Payment[]{p1, p2, p3, p4}, "Аня", 1, 12, 2025);
        List<String> list1 = FinanceReportProcessor.getMonthWithoutPayments(rep, 2025);
        List<String> list2 = Arrays.asList("Май", "Июнь", "Июль", "Август",
                "Сентябрь", "Октябрь", "Ноябрь", "Декабрь");
        assertEquals(list2, list1);//порядок важен
    }

    @Test
    void test_task12_2b() {
        Payment p1 = new Payment("Иванченко", 1, 1, 2025, 10000);
        Payment p2 = new Payment("Иванченко", 1, 2, 2025, 15000);
        Payment p3 = new Payment("Иванченко", 1, 3, 2025, 12000);
        Payment p4 = new Payment("Иванченко", 1, 4, 2025, 12000);

        FinanceReport rep = new FinanceReport(new Payment[]{p1, p2, p3, p4}, "Аня", 1, 12, 2025);
        List<String> list1 = FinanceReportProcessor.getMonthWithoutPayments(rep, 2025);

        List<String> list3 = Arrays.asList("Июнь", "Октябрь", "Сентябрь", "Июль",
                "Август", "Ноябрь", "Май", "Декабрь");
        assertEquals(new HashSet<>(list3), new HashSet<>(list1));
        // как множества сравниваем
        // ps: было интересно разобраться как еще можно сравнивать листы
    }


}
