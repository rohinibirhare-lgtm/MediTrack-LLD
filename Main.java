import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import static meditrack.Utils.Validator.parseIntInput;
import static meditrack.Utils.Validator.parseStringInput;

import meditrack.Constants.BillType;
import meditrack.Constants.Specialization;
import meditrack.Entity.Appointment;
import meditrack.Entity.Bill;
import meditrack.Entity.BillSummary;
import meditrack.Entity.Doctor;
import meditrack.Entity.Patient;
import meditrack.Exceptions.AppointmentNotFoundException;
import meditrack.Exceptions.InvalidDataException;
import meditrack.Services.AppointmentService;
import meditrack.Services.BillingService;
import meditrack.Services.DoctrorService;
import meditrack.Services.PatientService;
import meditrack.Utils.IdGenerator;
import meditrack.factory.BillFactory;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   MediTrack Application");
        System.out.println("================================");

        DoctrorService doctorService = new DoctrorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();
        BillingService billingService = new BillingService();

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("""
                    1. Add Doctor
                    2. View All Doctors
                    3. Delete Doctor

                    4. Add Patient
                    5. View All Patients
                    6. Delete Patient

                    7. Create Appointment
                    8. View All Appointments
                    9. Cancel Appointment

                    10. Search Patient By ID
                    11. Search Patient By Name
                    12. Search Patient By Age

                    13. Search Doctor By ID
                    14. Search Doctor By Name
                    15. Search Doctor By Specialization

                    16. Generate Bill
                    17. View Bill Summary
                    18. Search all patients by name
                    19. Exit""");
            System.out.println("Choice: ");
            try {
                choice = parseIntInput(sc.nextLine(), "Choice");
            } catch (InvalidDataException e) {
                System.out.println(e.getMessage() + " Try again");
                continue;
            }
            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter Doctor's name: ");
                        String doctorName = parseStringInput(sc.nextLine(), "Name");
                        System.out.println("Enter Doctor's age: ");
                        int doctorAge = parseIntInput(sc.nextLine(), "Age");
                        System.out.println("Enter Doctor's Fees: ");
                        double fees = parseIntInput(sc.nextLine(), "Fees");
                        System.out.println("Select Doctor's Specialization: ");
                        int counter = 1;
                        for (Specialization sp : Specialization.values()) {
                            System.out.println(counter++ + ". " + sp);
                        }
                        int specializationChoice;
                        try {
                            specializationChoice = parseIntInput(sc.nextLine(), "Specialization");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            continue;
                        }
                        Specialization specialization = Specialization.fromChoice(specializationChoice);

                        doctorService
                                .addDoctor(new Doctor(IdGenerator.getInstance().generateId(), doctorName, doctorAge,
                                        specialization, fees));
                        System.out.println("Doctor " + doctorName + " added");
                        break;

                    case 2:
                        List<Doctor> doctorList = doctorService.getAllDoctors();
                        if (doctorList.isEmpty()) {
                            System.out.println("Doctors Not Found!");
                        } else {
                            for (Doctor d : doctorList) {
                                d.displayInfo();
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Enter Doctor's id to delete: ");
                        int searchId;
                        try {
                            searchId = parseIntInput(sc.nextLine(), "Doctor Id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            break;
                        }

                        String docName = null;
                        List<Doctor> docList = doctorService.getAllDoctors();
                        for (Doctor d : docList) {
                            if (d.getId() == searchId) {
                                docName = d.getName();
                                doctorService.deleteDoctor(searchId);
                                System.out.println("Doctor " + docName + " deleted successfully!");
                                break;
                            } else {
                                System.out.println("Doctor Not Found with this ID!");
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Enter Patient's Name: ");
                        String patientName = parseStringInput(sc.nextLine(), "Name: ");
                        System.out.println("Enter Patient's Age");
                        int PatientAge = parseIntInput(sc.nextLine(), "Age");
                        System.out.println("Describe Patient Symtoms: ");
                        String symtoms = parseStringInput(sc.nextLine(), "Symtoms");

                        patientService.addPatient(
                                new Patient(IdGenerator.getInstance().generateId(), patientName, PatientAge, symtoms));
                        System.out.println("Patient added Successfully!");
                        break;
                    case 5:
                        List<Patient> patients = patientService.getAllPatient();
                        if (patients.isEmpty()) {
                            System.out.println("Patients Not Found!");
                        } else {
                            for (Patient p : patients) {
                                p.displayInfo();
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Enter Patient's id to delete:  ");
                        int patientSearchId;
                        try {
                            patientSearchId = parseIntInput(sc.nextLine(), "Patient Id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            break;
                        }

                        String PatName = null;
                        List<Patient> patientList = patientService.getAllPatient();
                        for (Patient p : patientList) {
                            if (p.getId() == patientSearchId) {
                                PatName = p.getName();
                                patientService.deletePatient(patientSearchId);
                                System.out.println("Patient " + PatName + " deleted successfully!");
                                break;
                            } else {
                                System.out.println("Patient Not Found with this ID!");
                            }
                        }
                        break;
                    case 7:
                        System.out.println("Create an Appointment: ");
                        System.out.println("Enter Doctor's id to set and Appointment: ");
                        int doctorApId;
                        try {
                            doctorApId = parseIntInput(sc.nextLine(), "Doctor id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            break;
                        }
                        System.out.println("Enter Patient's id to set and Appointment: ");
                        int patientAPId;
                        try {
                            patientAPId = parseIntInput(sc.nextLine(), "Patient id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            break;
                        }
                        System.out.println("Enter Appointment Date: ");
                        String date = parseStringInput(sc.nextLine(), "Appointment Date: ");
                        appointmentService.createAppointment(new Appointment(IdGenerator.getInstance().generateId(),
                                doctorService.searchDoctor(doctorApId),
                                patientService.searchPatient(patientAPId),
                                date));

                        break;
                    case 8:
                        List<Appointment> appointmentList = appointmentService.getAllAppointments();
                        if (appointmentList.isEmpty()) {
                            throw new AppointmentNotFoundException("No Appointment Found");
                        } else {
                            for (Appointment a : appointmentList) {
                                a.displayInfo();
                            }
                        }
                        break;
                    case 9:
                        System.out.println("Enter Appoinentment id to cancel:");
                        int appointmentId;
                        try {
                            appointmentId = parseIntInput(sc.nextLine(), "Appintment id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            break;
                        }
                        appointmentService.cancelAppointment(appointmentId);
                        System.out.println("Appointment canceled");
                        break;
                    case 10:
                        System.out.println("Enter the patient's id to be searched: ");
                        int searchPatientId;
                        try {
                            searchPatientId = parseIntInput(sc.nextLine(), "Patient Id: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            break;
                        }
                        patientService.searchPatient(searchPatientId).displayInfo();
                        break;
                    case 11:
                        System.out.println("Enter the patient's name to be searched: ");
                        String searchPatientByName;
                        try {
                            searchPatientByName = parseStringInput(sc.nextLine(), "Patient Name: ");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            break;
                        }
                        Patient patientByName = patientService.searchPatient(searchPatientByName, true);
                        if (patientByName != null) {
                            patientByName.displayInfo();
                        } else {
                            System.out.println("No patient by the name " + searchPatientByName + " found");
                        }
                        break;
                    case 12:
                        System.out.println("Enter the patient's age to be searched: ");
                        int searchPatientByAge;
                        try {
                            searchPatientByAge = parseIntInput(sc.nextLine(), "Patient name");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            break;
                        }
                        Patient patientByAge = patientService.searchPatient(searchPatientByAge, true);
                        if (patientByAge != null) {
                            patientByAge.displayInfo();
                        } else {
                            System.out.println("No patient by the name " + searchPatientByAge + " found");
                        }
                        break;
                    case 13:
                        System.out.println("Enter the doctor's id to be searched: ");
                        int searchDoctorById;
                        try {
                            searchDoctorById = parseIntInput(sc.nextLine(), "Doctor id");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            break;
                        }
                        Doctor idDoc = doctorService.searchDoctor(searchDoctorById);
                        if (idDoc != null) {
                            idDoc.displayInfo();
                        } else {
                            System.out.println("No Doctor by the name " + searchDoctorById + " found");
                        }
                        break;
                    case 14:
                        System.out.println("Enter the doctor's name to be searched: ");
                        String searchDoctorByName = "";
                        try {
                            searchDoctorByName = parseStringInput(sc.nextLine(), "Doctor name");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + " Try again");
                            break;
                        }
                        Doctor doc = doctorService.searchDoctor(searchDoctorByName, true);
                        if (doc != null) {
                            doc.displayInfo();
                        } else {
                            System.out.println("No Doctor by the name " + searchDoctorByName + " found");
                        }
                        break;
                    case 15:
                        System.out.println("Enter the specialization to search by: ");
                        int spCounter = 1;
                        for (Specialization sp : Specialization.values()) {
                            System.out.println(spCounter++ + ". " + sp);
                        }
                        int specializationSearchChoice;
                        try {
                            specializationSearchChoice = parseIntInput(sc.nextLine(), "Specialization");
                        } catch (InvalidDataException e) {
                            System.out.println(e.getMessage() + "Try again");
                            continue;
                        }
                        Specialization specializationSearchRes = Specialization.fromChoice(specializationSearchChoice);
                        Doctor spDoc = doctorService.searchDoctor(specializationSearchRes, true);
                        if (spDoc != null) {
                            spDoc.displayInfo();
                        } else {
                            System.out
                                    .println("No Doctor ith the specialization " + specializationSearchRes + " found");
                        }
                        break;
                    case 16:
                        System.out.println("Enter appointment id to get bill: ");
                        int apId = 0;
                        try {
                            apId = parseIntInput(sc.nextLine(), "Appointment id");
                        } catch (InvalidDataException e) {
                            System.out.println("Try again.");
                        }
                        Appointment ap = appointmentService.searchAppointment(apId);
                        Bill bill = BillFactory
                                .create(ap.getPatient().getAge() >= 60 ? BillType.SENIOR : BillType.STANDARD, ap);
                        billingService.addBill(bill);
                        System.out.println("Bill successfully created");
                        break;
                    case 17:
                        System.out.println("Enter bill id to get summary");
                        int billId = 0;
                        try {
                            billId = parseIntInput(sc.nextLine(), "Bill id");
                        } catch (InvalidDataException e) {
                            System.out.println("Try again.");
                        }
                        Bill summaryForBill = billingService.getBillById(billId);
                        BillSummary billSummary = BillSummary.getInstance();
                        billSummary.getBillSummary(summaryForBill);
                        break;
                    case 18:
                        System.out.println("search all patients by name: ");
                        String patientSearchName = parseStringInput(sc.nextLine(), "Name");
                        List<Patient> patients1 = patientService.searchAllPatientsByName(patientSearchName);
                        for (Patient searchedPatients: patients1) {
                            System.out.println(searchedPatients.getName() + " " + searchedPatients.getAge());
                        }
                        break;
                    case 19:
                        System.out.println("Bye!");
                        break;
                    default:
                        System.out.println("Wrong input. Try again");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }

        } while (choice != 18);
    }
}