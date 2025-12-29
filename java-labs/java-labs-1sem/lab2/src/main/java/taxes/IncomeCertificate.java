package taxes;

public final class IncomeCertificate {
    private final int year;
    private final String name, organization;
    private final double[] monthlyEarnings;

    public IncomeCertificate(int year, String name, String organization, double[] monthlyEarnings) {
        if (name == null || organization == null || monthlyEarnings == null) {
            throw new IllegalArgumentException("не могут быть null");
        }
        if (year <= 0 || monthlyEarnings.length != 12) {
            throw new IllegalArgumentException("года и месяцы должны быть >0 и 12 соответственно");
        }
        this.year = year;
        this.name = name;
        this.organization = organization;
        this.monthlyEarnings = new double[12];
        for (int i = 0; i < 12; i++) {
            this.monthlyEarnings[i] = monthlyEarnings[i];
        }
    }

    public int getYear() {
        return year;
    }

    public String getName() {
        return name;
    }

    public String getOrganization() {
        return organization;
    }

    public double[] getMonthlyEarnings() {
        double[] copy = new double[12];
        for (int i = 0; i < 12; i++) {
            copy[i] = monthlyEarnings[i];
        }
        return copy;
    }
}
