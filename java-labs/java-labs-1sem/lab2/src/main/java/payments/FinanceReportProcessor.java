package payments;
import java.util.ArrayList;
import java.util.List;

public class FinanceReportProcessor {
    public static FinanceReport getPaymentsWithStartingChar(FinanceReport finRep, char c) {
        List<Payment> listFiltered = new ArrayList<>();
        Payment pay;
        for (int i = 0; i < finRep.getPayments().length; i++) {
            pay = finRep.getPayments()[i];
            if (pay != null && !pay.getName().isEmpty()) {
                if (Character.toUpperCase(pay.getName().charAt(0)) == Character.toUpperCase(c)) {
                    listFiltered.add(new Payment(pay));
                }
            }
        }
        return new FinanceReport(listFiltered.toArray(new Payment[0]), finRep.getReporter(),
                finRep.getDay(), finRep.getMonth(), finRep.getYear());
    }

    public static FinanceReport getPaymentsWithAmountLessThan(FinanceReport finRep, int value) {
        List<Payment> listFiltered = new ArrayList<>();
        Payment pay;
        for (int i = 0; i < finRep.getPayments().length; i++) {
            pay = finRep.getPayments()[i];
            if (pay != null && pay.getAmount() < value) {
                listFiltered.add(new Payment(pay));
            }
        }
        return new FinanceReport(listFiltered.toArray(new Payment[0]), finRep.getReporter(),
                finRep.getDay(), finRep.getMonth(), finRep.getYear());
    }

    public static int getTotalOnDate(FinanceReport finRep, String date) {
        if(finRep == null || date == null){
            throw new IllegalArgumentException("фин репорт и дата не должны быть null");
        }

        String[] parts = date.split("\\.");
        if(parts.length != 3){
            throw new IllegalArgumentException("у даты неверный формат");
        }

        int dd, mm, year;

        try{
            dd = Integer.parseInt(parts[0]);
            mm = Integer.parseInt(parts[1]);
            year = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("дата должна быть целым числом");
        }

        if(year < 0 || year > 99){
            throw new IllegalArgumentException("год должен быть в диапазоне 0-99");
        }

        int fullYear = 2000 + year;// т.к в тестах я писал год в формате yyyy

        int allPay = 0;

        for(Payment pay : finRep.getPayments()){
            if(pay != null && pay.getDay() == dd && pay.getMonth() == mm && pay.getYear() == fullYear){
                allPay += pay.getAmount();
            }
        }
        return allPay;
    }

    public static List<String> getMonthWithoutPayments(FinanceReport finRep, int year){
        if(finRep == null){
            throw new IllegalArgumentException("фин репорт не должен быть null");
        }
        if(year <= 0){
            throw new IllegalArgumentException("год должен быть >0");
        }

        boolean[] monthHasPayment = new boolean[12];

        for(Payment pay : finRep.getPayments()){
            if(pay != null && pay.getYear() == year){
                monthHasPayment[pay.getMonth()-1] = true;
            }
        }

        String[] months = {"Январь", "Февраль", "Март", "Апрель",
                "Май", "Июнь", "Июль", "Август",
                "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};

        List<String> res = new ArrayList<>();
        for(int i = 0; i < 12; i++){
            if(!monthHasPayment[i]){
                res.add(months[i]);
            }
        }
        return res;
    }
}


