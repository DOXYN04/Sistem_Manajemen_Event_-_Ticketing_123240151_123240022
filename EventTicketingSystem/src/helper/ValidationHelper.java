package helper;

public class ValidationHelper {

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}