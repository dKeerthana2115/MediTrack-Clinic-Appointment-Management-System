import com.airtribe.meditrack.exception.InvalidDataException;

public abstract class MedicalEntity {
    protected Long id;

    public MedicalEntity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public abstract void validate() throws InvalidDataException;

    public abstract String getEntityType();

    public abstract double generateBill();
}
