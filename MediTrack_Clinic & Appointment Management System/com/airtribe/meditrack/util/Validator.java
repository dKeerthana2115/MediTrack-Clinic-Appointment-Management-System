import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {

    public static void validatePositiveInt(int value, String fieldName) throws InvalidDataException {
        if (value <= 0) {
            throw new InvalidDataException(fieldName + " must be positive");
        }
    }

    public static void validateStringNotEmpty(String value, String fieldName) throws InvalidDataException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidDataException(fieldName + " cannot be null or empty");
        }
    }
}
