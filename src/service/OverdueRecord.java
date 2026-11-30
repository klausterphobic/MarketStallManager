package service;

import model.Stall;
import model.Vendor;

public class OverdueRecord {
    private final Vendor vendor;
    private final Stall stall;
    private final double amount;
    private final long daysOverdue;
    private final long periods;

    public OverdueRecord(Vendor vendor, Stall stall, double amount, long daysOverdue, long periods) {
        this.vendor = vendor;
        this.stall = stall;
        this.amount = amount;
        this.daysOverdue = daysOverdue;
        this.periods = periods;
    }

    public Vendor getVendor() { return vendor; }
    public Stall getStall() { return stall; }
    public double getAmount() { return amount; }
    public long getDaysOverdue() { return daysOverdue; }
    public long getPeriods() { return periods; }
}