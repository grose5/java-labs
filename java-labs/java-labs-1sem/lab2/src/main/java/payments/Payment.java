package payments;

import java.util.Objects;

public class Payment {
    private String name;
    private int day, month, year;
    private int amount;

    public Payment(String name, int day, int month, int year, int paymentAmount) {
        if (day <= 0 || day > 31 || month <= 0 || month > 12 || year <= 0 || paymentAmount < 0)
            throw new IllegalArgumentException("Некорректные данные");
        this.name = name;
        this.day = day;
        this.month = month;
        this.year = year;
        this.amount = paymentAmount;
    }

    public Payment(Payment pay) {
        this.name = pay.name;
        this.day = pay.day;
        this.month = pay.month;
        this.year = pay.year;
        this.amount = pay.amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        if (0 < day && day < 32) {
            this.day = day;
        } else {
            throw new IllegalArgumentException("Некорректный день.");
        }
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        if (0 < month && month < 13) {
            this.month = month;
        } else {
            throw new IllegalArgumentException("Некорректный месяц.");
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (0 < year) {
            this.year = year;
        } else {
            throw new IllegalArgumentException("Некорректный год.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Некорректный платеж.");
        }
        this.amount = amount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return day == payment.day && month == payment.month && year == payment.year && amount == payment.amount && Objects.equals(name, payment.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, day, month, year, amount);
    }

    @Override
    public String toString() {
        return "Payment{" +
                "name='" + name + '\'' +
                ", day=" + day +
                ", month=" + month +
                ", year=" + year +
                ", amount=" + amount +
                '}';
    }
}
