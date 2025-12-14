import java.util.List;
import java.util.ArrayList;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Patient extends Person implements Billable, Cloneable {

    public Patient(String name, int age, String address, String phone) throws InvalidDataException {
        super(name, age, address, phone);
    }

    public Long getPatientId() {
        return getId(); // Use inherited id from MedicalEntity
    }

    public void display() {
        System.out.println("Patient Details:");
        super.display();
    }

    // Method Overloading - searchPatient by different parameters
    public Patient searchPatient(Long patientId) {
        if (this.getId().equals(patientId)) {
            return this;
        }
        return null;
    }

    public List<Patient> searchPatient(String name) {
        List<Patient> result = new ArrayList<>();
        if (this.getName().equals(name)) {
            result.add(this);
        }
        return result;
    }

    public List<Patient> searchPatient(int age) {
        List<Patient> result = new ArrayList<>();
        if (this.getAge() == age) {
            result.add(this);
        }
        return result;
    }

    // Method Overriding - base implementation
    @Override
    public double generateBill() {
        return 100.0; // Base consultation fee
    }

    @Override
    public String getEntityType() {
        return "Patient";
    }
    
    // Deep copy implementation
    @Override
    public Patient clone() throws CloneNotSupportedException {
        Patient cloned = (Patient) super.clone();
        // Deep copy any mutable nested objects if they exist
        return cloned;
    }

}
