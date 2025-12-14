import com.airtribe.meditrack.exception.InvalidDataException;

public class Person extends MedicalEntity {
    private String name;
    private int age;
    private String address;
    private String phone;

    public Person(String name, int age, String address, String phone) throws InvalidDataException {
        super(IdGenerator.generateId());
        setName(name);
        setAge(age);
        setAddress(address);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidDataException {
        Validator.validateStringNotEmpty(name, "Name");
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidDataException {
        Validator.validatePositiveInt(age, "Age");
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) throws InvalidDataException {
        Validator.validateStringNotEmpty(address, "Address");
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) throws InvalidDataException {
        Validator.validateStringNotEmpty(phone, "Phone");
        this.phone = phone;
    }

    public void display() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
    }

    @Override
    public void validate() throws InvalidDataException {
        Validator.validateStringNotEmpty(name, "Name");
        Validator.validatePositiveInt(age, "Age");
        Validator.validateStringNotEmpty(address, "Address");
        Validator.validateStringNotEmpty(phone, "Phone");
    }

    @Override
    public String getEntityType() {
        return "Person";
    }

    @Override
    public double generateBill() {
        return 0.0; // Base person has no billing
    }
}