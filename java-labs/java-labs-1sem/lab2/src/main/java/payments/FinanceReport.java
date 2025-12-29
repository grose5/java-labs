package payments;

public class FinanceReport {
    private final Payment[] payments;
    private final String reporter;
    private final int day;
    private final int month;
    private final int year;

    public FinanceReport(){
        this.payments = new Payment[0];
        this.reporter = "";
        this.day = 0;
        this.month = 0;
        this.year = 0;
    }

    public FinanceReport(Payment[] arrPayAm, String nameRep, int dayRep, int month, int yearRep){
        if (dayRep <= 0 || dayRep > 31 || month <= 0 || month > 12 || yearRep <= 0 || nameRep == null || arrPayAm == null)
            throw new IllegalArgumentException("Некорректные данные");
        this.payments = arrPayAm;
        this.reporter = nameRep;
        this.day = dayRep;
        this.month = month;
        this.year = yearRep;
    }

    public FinanceReport(FinanceReport finRep){
        this.reporter = finRep.reporter;
        this.day = finRep.day;
        this.month = finRep.month;
        this.year = finRep.year;
        this.payments = new Payment[finRep.payments.length];
        for(int i = 0; i < finRep.payments.length; i++){
            this.payments[i] = new Payment(finRep.payments[i]);
        }
    }

    public String getReporter(){
        return reporter;
    }

    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    public int getLenArrPayAm(){
        return payments.length;
    }

    public Payment getPayment(int i){
        if (i < 0 || i >= payments.length){
            throw new IllegalArgumentException("Некорректный индекс платежа.");
        }
        return payments[i];
    }

    public void setPayment(int i, Payment pay){
        if (i < 0 || i >= payments.length){
            throw new IllegalArgumentException("Некорректный индекс платежа.");
        }
        if(pay == null){
            throw new IllegalArgumentException("Платеж не задан.");
        }
        payments[i] = pay;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[Автор: ");
        sb.append(getReporter());
        sb.append(String.format(", дата: %d.%d.%d, Платежи: [\n", day, month, year));
        int rub, cop;
        Payment item;
        for(int i = 0; i < payments.length; i++){
            item = payments[i];
            if(item != null){
                rub = item.getAmount() / 100;
                cop = item.getAmount() % 100;
                sb.append(String.format("\t Плательщик: %s , дата: %d.%d.%d сумма: %03d руб. %02d коп. ",
                        item.getName(), item.getDay(), item.getMonth(), item.getYear(), rub, cop));
                if (i < payments.length - 1){
                    sb.append("\n");
                }
            }
        }
        sb.append("]]");
        return sb.toString();
    }

    public Payment[] getPayments() {
        return payments;
    }
}
