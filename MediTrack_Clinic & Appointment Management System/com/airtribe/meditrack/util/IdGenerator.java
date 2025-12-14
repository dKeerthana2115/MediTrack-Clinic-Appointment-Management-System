public class IdGenerator {
    private static Long counter = 0L;

    public static synchronized Long generateId() {
        return counter++;
    }
}