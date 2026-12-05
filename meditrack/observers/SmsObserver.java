package meditrack.observers;

import meditrack.Entity.Appointment;
import meditrack.Interfaces.Observer;

public class SmsObserver implements Observer {
    @Override
    public void update(Appointment appointment) {
        System.out.println("SMS -> Your appointment with Dr." + appointment.getDoctor().getName()
            + " is " + appointment.getAppointmentStatus() + " on " + appointment.getAppointmentDate()
        );
    }
}
