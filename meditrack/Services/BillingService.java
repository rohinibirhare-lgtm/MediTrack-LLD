package meditrack.Services;

import meditrack.Entity.Bill;
import meditrack.Interfaces.Searchable;
import meditrack.Utils.DataStore;

public class BillingService implements Searchable<Bill> {
    private DataStore<Bill> bills;

    public BillingService() {
        this.bills = new DataStore<>();
    }

    public DataStore<Bill> getBills() {
        return bills;
    }

    @Override
    public Bill searchById(int id) {
        for (Bill b: bills.getAll()) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public Bill getBillById (int id) {
        return searchById(id);
    }

    public void addBill(Bill bill) {
        this.bills.add(bill);
    }
}
