package rental;

public class RentalProperty {
    String tenantName;
    double monthlyRent;
    int leaseMonths;
    String propertyUnit;
    double paidAmount;

    public String getTenantName() {
        return tenantName;
    }

    public RentalProperty(String tenantName, double monthlyRent, int leaseMonths, String propertyUnit, double paidAmount) {
        this.tenantName = tenantName;
        this.monthlyRent = monthlyRent;
        this.leaseMonths = leaseMonths;
        this.propertyUnit = propertyUnit;
        this.paidAmount = paidAmount;
    }

    public double getTotalLeaseCost() {
        return this.monthlyRent * this.leaseMonths;
    }

    public double getRemainingBalance() {
        return getTotalLeaseCost() - this.paidAmount;
    }

    public String dispRentalInfo() {
        return "Tenant: " + this.tenantName
                + ", Unit: " + this.propertyUnit
                + ", Monthly Rent: " + this.monthlyRent
                + ", Lease Months: " + this.leaseMonths
                + ", Paid: " + this.paidAmount
                + ", Remaining Balance: " + getRemainingBalance();
    }
}
