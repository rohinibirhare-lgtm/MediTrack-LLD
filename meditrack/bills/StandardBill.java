package meditrack.bills;

import meditrack.Entity.Appointment;
import meditrack.Entity.Bill;

public class StandardBill extends Bill {

    public StandardBill (int id, Appointment ap) {
        super(id, ap);
    }

    @Override
    public double calculateAmount() {
        return calculateTax(this.getAmount()) * 1.18;
    }
}
