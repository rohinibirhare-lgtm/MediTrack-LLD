package meditrack.factory;

import meditrack.Constants.BillType;
import meditrack.Entity.Appointment;
import meditrack.Entity.Bill;
import meditrack.Exceptions.InvalidDataException;
import meditrack.Utils.IdGenerator;
import meditrack.bills.SeniorCitizenBill;
import meditrack.bills.StandardBill;

public class BillFactory {
    public static Bill create (BillType type, Appointment ap) {
        return switch (type) {
            case STANDARD -> new StandardBill(
                    IdGenerator.getInstance().generateId(),
                    ap
            );
            case SENIOR -> new SeniorCitizenBill(
                    IdGenerator.getInstance().generateId(),
                    ap
            );
            default -> throw new InvalidDataException("Not applicable");
        };
    }
}
