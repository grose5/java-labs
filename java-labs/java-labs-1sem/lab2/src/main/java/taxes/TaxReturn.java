package taxes;

public final class TaxReturn {
    private final int year;
    private final String name;
    private final double[] monthlyEarnings, cumulativeEarnings, cumulativeTaxes;

    public TaxReturn(int year, String name, IncomeCertificate... certificates) {
        if (name == null || certificates == null) {
            throw new IllegalArgumentException("не могут быть null");
        }

        if (certificates.length == 0) {
            throw new IllegalArgumentException("должна быть хотя бы одна справка");
        }

        for (IncomeCertificate cert : certificates) {
            if (cert == null || cert.getYear() != year || !cert.getName().equals(name)) {
                throw new IllegalArgumentException("справки должны принадлежать одному человеку и быть за один и тот же год");
            }
        }

        this.year = year;
        this.name = name;

        this.monthlyEarnings = new double[12];//доход за каждый месяц
        this.cumulativeEarnings = new double[12];//доход за год
        this.cumulativeTaxes = new double[12];//налог за год

        for (IncomeCertificate cert : certificates) {
            double[] earnings = cert.getMonthlyEarnings();
            for (int i = 0; i < 12; i++) {
                this.monthlyEarnings[i] += earnings[i];
            }
        }

        double total = 0;
        for (int i = 0; i < 12; i++) {
            total += this.monthlyEarnings[i];
            this.cumulativeEarnings[i] = total;
            this.cumulativeTaxes[i] = calculateIncomeTax(total);
        }
    }

    private double calculateIncomeTax(double totalIncome) {
        if (totalIncome <= 24000) return 0;
        else if (totalIncome <= 240000) return (totalIncome - 24000) * 0.13;
        else {
            double tax1 = (240000 - 24000) * 0.13;
            double tax2 = (totalIncome - 240000) * 0.20;
            return tax1 + tax2;
        }
    }

    public int getYear() {
        return year;
    }

    public String getName() {
        return name;
    }

    public double[] getMonthlyEarnings() {
        double[] copy = new double[12];
        for (int i = 0; i < 12; i++) {
            copy[i] = monthlyEarnings[i];
        }
        return copy;
    }

    public double[] getCumulativeEarnings() {
        double[] copy = new double[12];
        for (int i = 0; i < 12; i++) {
            copy[i] = cumulativeEarnings[i];
        }
        return copy;
    }

    public double[] getCumulativeTaxes() {
        double[] copy = new double[12];
        for (int i = 0; i < 12; i++) {
            copy[i] = cumulativeTaxes[i];
        }
        return copy;
    }

    public double getTotalTaxForYear() {
        return cumulativeTaxes[11];
    }
}
