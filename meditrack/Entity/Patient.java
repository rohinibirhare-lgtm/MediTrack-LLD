package meditrack.Entity;

public class Patient extends Person {
    private String symptoms;

    public Patient(int id, String name, int age, String symptoms){
        super(id, name, age);
        this.symptoms = symptoms;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient " + this.getName() + " of age " + this.getAge() + " has " + this.symptoms + " symptoms");
    }

    @Override
    public Patient clone() {
        try {
            return (Patient) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

}
