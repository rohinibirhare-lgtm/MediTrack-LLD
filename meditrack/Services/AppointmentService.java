package meditrack.Services;

import meditrack.Constants.AppointmentStatus;
import meditrack.Entity.Appointment;
import meditrack.Interfaces.Searchable;
import meditrack.Utils.DataStore;
import meditrack.observers.EmailObserver;
import meditrack.observers.SmsObserver;

import java.util.List;

public class AppointmentService implements Searchable<Appointment> {
    private DataStore<Appointment> appointments = new DataStore<>();

    public void createAppointment (Appointment ap) {
        appointments.add(ap);
        ap.setAppointmentStatus(AppointmentStatus.CONFIRMED);
        ap.addObservers(new SmsObserver());
        ap.addObservers(new EmailObserver());
        ap.notifyAllObservers();
    }

    public List<Appointment> getAllAppointments () {
        return appointments.getAll();
    }

    public void cancelAppointment (int id) {
        Appointment ap = searchById(id);
        assert ap != null;
        ap.setAppointmentStatus(AppointmentStatus.CANCELLED);
        ap.notifyAllObservers();
        ap.removeAllObservers();
        appointments.remove(ap);
    }

    @Override
    public Appointment searchById(int id) {
        for (Appointment ap: appointments.getAll()) {
            if (ap.getId() == id) {
                return ap;
            }
        }
        return null;
    }

    public Appointment searchAppointment (int id) {
        return searchById(id);
    }
}
