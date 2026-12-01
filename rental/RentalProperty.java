package rental;

public class RentalProperty {
    // Fields storing tenant, lease, property unit, and payment details
    String tenantName;
    double monthlyRent;
    int leaseMonths;
    String propertyUnit;
    double paidAmount;

    // Returns the name of the tenant assigned to the property
    public String getTenantName() {
        return tenantName;
    }

    // Parameterized constructor to initialize a RentalProperty object
    public RentalProperty(String tenantName, double monthlyRent, int leaseMonths, String propertyUnit, double paidAmount) {
        this.tenantName = tenantName;
        this.monthlyRent = monthlyRent;
        this.leaseMonths = leaseMonths;
        this.propertyUnit = propertyUnit;
        this.paidAmount = paidAmount;
    }

    // Calculates the total rent cost over the entire lease duration
    public double getTotalLeaseCost() {
        return this.monthlyRent * this.leaseMonths;
    }

    // Calculates how much rent remains unpaid for the lease term
    public double getRemainingBalance() {
        return getTotalLeaseCost() - this.paidAmount;
    }

    // Formats and returns a summary string of the rental and payment status
    public String dispRentalInfo() {
        return "Tenant: " + this.tenantName
                + ", Unit: " + this.propertyUnit
                + ", Monthly Rent: " + this.monthlyRent
                + ", Lease Months: " + this.leaseMonths
                + ", Paid: " + this.paidAmount
                + ", Remaining Balance: " + getRemainingBalance();
    }
}
