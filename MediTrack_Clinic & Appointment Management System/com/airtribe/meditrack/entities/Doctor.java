import com.airtribe.meditrack.exception.InvalidDataException;

public class Doctor extends Person {

    private String specialty;

    public Doctor(String specialty, String name, int age, String address, String phone)
            throws InvalidDataException {
        super(name, age, address, phone);
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        try {
            Validator.validateStringNotEmpty(specialty, "Specialty");
        } catch (InvalidDataException e) {
            e.printStackTrace();
        }
        this.specialty = specialty;
    }

    public void display() {
        System.out.println("Doctor Details:");
        super.display();
        System.out.println("Specialty: " + specialty);
    }

    @Override
    public String getEntityType() {
        return "Doctor";
    }

    @Override
    public double generateBill() {
        return 500.0; // Doctor consultation fee
    }

}
